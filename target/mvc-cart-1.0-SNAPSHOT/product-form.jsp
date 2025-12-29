<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<form method="post" action="products">
    <input type="hidden" name="id" value="${product.id}">
    Name: <input name="name" value="${product.name}"><br>
    Price: <input name="price" value="${product.price}"><br>
    Description: <input name="description" value="${product.description}"><br>
    <button>Save</button>
</form>
