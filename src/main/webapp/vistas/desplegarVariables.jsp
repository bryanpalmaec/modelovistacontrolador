<%--
  Created by IntelliJ IDEA.
  User: bryan
  Date: 25/11/2025
  Time: 18:48
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Despliegue de variables</title>
</head>
<body>
<h1>Despliegue de variables</h1>
Variables en el alcance de request: ${mensaje}
<br>
Variables en el alcance de Session:
Base: ${rectangulo.base}
Altura: ${rectangulo.altura}
Area: ${rectangulo.area}
<br>
<a href="${pageContext.request.contextPath}/index.jsp">Ir al inicio</a>

</body>
</html>
