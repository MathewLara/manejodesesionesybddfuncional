<%--
  Created by IntelliJ IDEA.
  User: mathe
  Date: 20/11/2025
  Time: 21:02
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="models.Producto" %>
<%@ page import="models.Categoria" %>
<%@ page import="java.util.List" %>
<%
    Producto producto = (Producto) request.getAttribute("producto");
    List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");
    String titulo = (producto.getId() != null && producto.getId() > 0) ? "Editar Producto" : "Crear Producto";
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><%= titulo %></title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/estilos.css">
</head>
<body>
<div class="main-container" style="max-width: 600px;">
    <h1><%= titulo %></h1>

    <form action="<%= request.getContextPath() %>/productos/form" method="post">
        <input type="hidden" name="id" value="<%= (producto.getId() != null) ? producto.getId() : "" %>">

        <div class="form-group">
            <label>Nombre:</label>
            <input type="text" name="nombre" value="<%= (producto.getNombre() != null) ? producto.getNombre() : "" %>" required>
        </div>

        <div class="form-group">
            <label>Precio:</label>
            <input type="number" step="0.01" name="precio" value="<%= producto.getPrecio() > 0 ? producto.getPrecio() : "" %>" required>
        </div>

        <div class="form-group">
            <label>Stock:</label>
            <input type="number" name="stock" value="<%= producto.getStock() %>" required>
        </div>

        <div class="form-group">
            <label>Categoría:</label>
            <select name="categoria" required>
                <option value="">-- Seleccionar --</option>
                <% for(Categoria c : categorias) { %>
                <option value="<%= c.getId() %>"
                        <%= (producto.getCategoria() != null && c.getId().equals(producto.getCategoria().getId())) ? "selected" : "" %>>
                    <%= c.getNombre() %>
                </option>
                <% } %>
            </select>
        </div>

        <div class="form-group">
            <label>Descripción:</label>
            <input type="text" name="descripcion" value="<%= (producto.getDescripcion() != null) ? producto.getDescripcion() : "" %>">
        </div>

        <div class="form-group">
            <label>Fecha Elaboración (YYYY-MM-DD):</label>
            <input type="date" name="fecha_elaboracion" value="<%= producto.getFechaElaboracion() %>">
        </div>

        <div class="form-group">
            <label>Fecha Caducidad (YYYY-MM-DD):</label>
            <input type="date" name="fecha_caducidad" value="<%= producto.getFechaCaducidad() %>">
        </div>

        <div class="btn-group" style="margin-top: 20px;">
            <input type="submit" value="Guardar" class="btn btn-blue">
            <a href="<%= request.getContextPath() %>/productos.html" class="btn btn-gray">Cancelar</a>
        </div>
    </form>
</div>
</body>
</html>
