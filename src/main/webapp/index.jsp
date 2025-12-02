<%--
  Created by IntelliJ IDEA.
  User: bryan
  Date: 25/11/2025
  Time: 18:49
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Modelo vista controlador</title>
</head>
<body>
<h1>Modelo Vista Controlador</h1>
<br>
<div style="color: red">${mensaje}</div>
<br>
<a href="${pageContext.request.contextPath}/ServletControlador">Link al servlet controlador sin parametros</a>
<br>
<a href="${pageContext.request.contextPath}/ServletControlador?accion=agregarVariables">Link al servlet controlador para agregar variables</a>
<br>
<a href="${pageContext.request.contextPath}/ServletControlador?accion=listarVariables">Link al servlet controlador para listar variables</a>
</body>
</html>
