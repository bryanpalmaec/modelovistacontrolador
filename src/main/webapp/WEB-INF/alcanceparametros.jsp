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
    <title>Alcance de parametros</title>
</head>
<body>
<h1>Alcance de parametros</h1>
<br>
Variables de request
Base: ${rectanguloRequest.base}
Altura: ${rectanguloRequest.altura}
Area: ${rectanguloRequest.area}

<br>
Variables de session
Base: ${rectanguloSession.base}
Altura: ${rectanguloSession.altura}
Area: ${rectanguloSession.area}

<br>
Variables de aplicacion
Base: ${rectanguloApplication.base}
Altura: ${rectanguloApplication.altura}
Area: ${rectanguloApplication.area}

<br>
<a href="${pageContext.request.contextPath}/index.jsp">Regresar al inicio</a>

</body>
</html>
