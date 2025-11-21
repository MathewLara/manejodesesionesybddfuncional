<%--
  Created by IntelliJ IDEA.
  User: mathe
  Date: 20/11/2025
  Time: 20:35
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Optional" %>
<%@ page import="models.Producto" %>

<%
    // Recuperamos los datos que envió el Servlet
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    Optional<String> username = (Optional<String>) request.getAttribute("username");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado Productos</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/estilos.css">
</head>
<body>

<div class="main-container">
    <h1>Listado de productos</h1>

    <% if (username.isPresent()) { %>
    <div style="color: #3498db; font-weight: bold; margin-bottom: 10px;">
        Hola <%= username.get() %> + Bienvenido!
    </div>

    <p><a href="<%= request.getContextPath() %>/productos/form" class="btn btn-blue">Crear un producto</a></p>
    <% } %>

    <table>
        <thead>
        <tr>
            <th>ID Producto</th>
            <th>Nombre del Producto</th>
            <th>Categoría</th>
            <th>Stock</th>
            <th>Descripción</th>
            <th>Fecha Elaboración</th>
            <th>Fecha Caducidad</th>
            <th>Condición</th>

            <% if (username.isPresent()) { %>
            <th>Precio</th>
            <th>Acción</th>
            <% } %>
        </tr>
        </thead>
        <tbody>
        <% for (Producto p : productos) { %>
        <tr>
            <td><%= p.getId() %></td>

            <td><%= p.getNombre() %></td>

            <td><%= (p.getCategoria() != null) ? p.getCategoria().getNombre() : "" %></td>
            <td><%= p.getStock() %></td>
            <td><%= p.getDescripcion() %></td>
            <td><%= p.getFechaElaboracion() %></td>
            <td><%= p.getFechaCaducidad() %></td>
            <td><%= p.getCondicion() %></td> <% if (username.isPresent()) { %>
            <td><%= p.getPrecio() %></td>
            <td>
                <a href="<%= request.getContextPath() %>/agregar-carro?id=<%= p.getId() %>" style="color: blue;">Agregar al carro</a>

                | <a href="<%= request.getContextPath() %>/eliminar?id=<%= p.getId() %>" onclick="return confirm('¿Eliminar?');" style="color: red;">Eliminar</a>
            </td>
            <% } %>
        </tr>
        <% } %>
        </tbody>
    </table>

    <br>
    <div style="text-align: center;">
        <a href="<%= request.getContextPath() %>/index.html" class="btn btn-gray">Volver al Inicio</a>
    </div>
</div>

</body>
</html>
