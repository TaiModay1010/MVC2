package controller;

import dao.ProductDAO;
import model.Cart;
import model.Product;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private ProductDAO dao = new ProductDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String action = req.getParameter("action");

        try {
            if ("add".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Product p = dao.findById(id);
                if (p != null) cart.add(p);
                resp.sendRedirect("cart"); // luôn redirect về /cart
            } else if ("remove".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                cart.remove(id);
                resp.sendRedirect("cart");
            } else if ("clear".equals(action)) {
                cart.clear();
                resp.sendRedirect("cart");
            } else {
                req.getRequestDispatcher("cart.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
