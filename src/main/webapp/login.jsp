<%-- 
    Document   : login
    Created on : 2 sept. 2025, 10:29:15 p. m.
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Login</title>
    </head>
    <body>
        <h2>Iniciar Sesión</h2>
        <form action="sv_login" method="post">
            <label for="correo">Correo:</label>
            <input type="email" name="correo" id="correo" required><br><br>

            <label for="clave">Clave:</label>
            <input type="password" name="clave" id="clave" required><br><br>

            <button type="submit">Ingresar</button>
        </form>
        <a href="registrousuarios.jsp">Registrarse</a>
    </body>
</html>
