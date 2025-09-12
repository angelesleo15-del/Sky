<%-- 
    Document   : registrousuarios
    Created on : 2 sept. 2025, 6:42:51 p. m.
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Registro</title>
</head>
<body>
<h2>Registro de Usuario</h2>
<form action="sv_usuarios" method="post">
    <label for="nombre">Nombre:</label>
    <input type="text" name="nombre" id="nombre" required><br><br>

    <label for="correo">Correo:</label>
    <input type="email" name="correo" id="correo" required><br><br>

    <label for="clave">Clave:</label>
    <input type="password" name="clave" id="clave" required><br><br>

    <button type="submit">Registrar</button>
</form>
<a href="login.jsp">Volver al login</a>
</body>
</html>

