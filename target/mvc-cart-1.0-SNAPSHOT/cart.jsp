<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Cart</h2>
<a href="products">Back to Products</a>
<br><br>

<c:if test="${not empty sessionScope.cart.items}">
    <table border="1">
        <tr>
            <th>Name</th>
            <th>Qty</th>
            <th>Total</th>
            <th>Action</th>
        </tr>

        <c:forEach var="item" items="${sessionScope.cart.items.values()}">
            <tr>
                <td>${item.product.name}</td>
                <td>${item.quantity}</td>
                <td>${item.totalPrice}</td>
                <td>
                    <a href="cart?action=remove&id=${item.product.id}">Remove</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <h3>Total: ${sessionScope.cart.totalPrice}</h3>
    <a href="cart?action=clear">Clear Cart</a>
</c:if>

<c:if test="${empty sessionScope.cart.items}">
    <p>Your cart is empty.</p>
</c:if>
