<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Product List</h2>
<a href="products?action=new">Add Product</a> |
<a href="cart">View Cart</a>

<table border="1">
  <tr>
    <th>Name</th><th>Price</th><th>Action</th>
  </tr>

  <c:forEach var="p" items="${products}">
    <tr>
      <td>${p.name}</td>
      <td>${p.price}</td>
      <td>
        <a href="products?action=edit&id=${p.id}">Edit</a>
        <a href="products?action=delete&id=${p.id}">Delete</a>
        <a href="cart?action=add&id=${p.id}">Add to Cart</a>

      </td>
    </tr>
  </c:forEach>
</table>
