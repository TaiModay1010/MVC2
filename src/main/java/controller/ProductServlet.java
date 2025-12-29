package controller;

import dao.ProductDAO;
import model.Product;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private ProductDAO dao = new ProductDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("product-form.jsp").forward(req, resp);
                    break;
                case "edit":
                    int id = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("product", dao.findById(id));
                    req.getRequestDispatcher("product-form.jsp").forward(req, resp);
                    break;
                case "delete":
                    dao.delete(Integer.parseInt(req.getParameter("id")));
                    resp.sendRedirect("products");
                    break;
                default:
                    req.setAttribute("products", dao.findAll());
                    req.getRequestDispatcher("product-list.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String id = req.getParameter("id");
            Product p = new Product(
                    id == null || id.isEmpty() ? 0 : Integer.parseInt(id),
                    req.getParameter("name"),
                    Double.parseDouble(req.getParameter("price")),
                    req.getParameter("description")
            );

            if (p.getId() == 0) dao.insert(p);
            else dao.update(p);

            resp.sendRedirect("products");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
