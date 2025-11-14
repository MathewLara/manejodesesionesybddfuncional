<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 10/11/2025
  Time: 8:21
  To change this template use File | Settings | File Templates.
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <title>Inicio de Sesión</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>

<div class="main-container" style="max-width: 450px;"> <h1>Bienvenido</h1>
    <h2>Iniciar Sesión</h2>

    <form action="${pageContext.request.contextPath}/login" method="post">

        <div class="form-group">
            <label for="user">Usuario:</label>
            <input type="text" id="user" name="user" placeholder="Ej: admin" required>
        </div>

        <div class="form-group">
            <label for="password">Contraseña:</label>
            <input type="password" id="password" name="password" placeholder="Ingrese su contraseña" required>
        </div>

        <div class="form-group">
            <input type="submit" value="Entrar" class="btn btn-blue" style="width: 100%; margin-top: 10px;">
        </div>

    </form>

    <div style="margin-top: 20px;">
        <a href="${pageContext.request.contextPath}/index.html" class="btn btn-gray">Volver al Inicio</a>
    </div>

</div>

</body>
</html>