<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 13/11/2025
  Time: 8:49
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" import="models.*" %>
<% DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro"); %>
<html>
<head>
    <title>Carro de Compras</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

<div class="main-container">
    <h1>Carro de Compras</h1>

    <% if (detalleCarro == null || detalleCarro.getItems().isEmpty()) { %>
    <p>🛒 Tu carro de compras está vacío.</p>
    <br>
    <a href="<%= request.getContextPath() %>/productos.html" class="btn btn-blue">Ir a Comprar</a>
    <% } else { %>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Precio</th>
            <th>Cantidad</th>
            <th>Subtotal</th>
        </tr>
        </thead>
        <tbody>
        <% for (ItemCarro item : detalleCarro.getItems()) { %>
        <tr>
            <td><%= item.getProducto().getId() %></td>
            <td><%= item.getProducto().getNombre() %></td>
            <td>$<%= String.format("%.2f", item.getProducto().getPrecio()) %></td>
            <td><%= item.getCantidad() %></td>
            <td>$<%= String.format("%.2f", item.getSubtotal()) %></td>
        </tr>
        <% } %>
        <tr>
            <td colspan="4" style="text-align: right; font-weight:bold;">Subtotal:</td>
            <td style="font-weight:bold;">$<%= String.format("%.2f", detalleCarro.getSubtotal()) %></td>
        </tr>
        <tr>
            <td colspan="4" style="text-align: right; font-weight:bold;">IVA 15%:</td>
            <td style="font-weight:bold;">$<%= String.format("%.2f", detalleCarro.getIva()) %></td>
        </tr>
        <tr>
            <td colspan="4" style="text-align: right; font-weight:bold; color: #27ae60; font-size: 1.2rem;">Total:</td>
            <td style="font-weight:bold; color: #27ae60; font-size: 1.2rem;">$<%= String.format("%.2f", detalleCarro.getTotal()) %></td>
        </tr>
        </tbody>
    </table>

    <div class="btn-group">
        <a href="<%= request.getContextPath() %>/productos.html" class="btn btn-blue">Seguir Comprando</a>
        <a href="<%= request.getContextPath()%>/generar-factura-pdf" target="_blank" class="btn btn-red">📄 Descargar Factura PDF</a>
        <a href="<%= request.getContextPath() %>/index.html" class="btn btn-gray">Volver</a>
    </div>
    <% } %>
</div>

</body>
</html>