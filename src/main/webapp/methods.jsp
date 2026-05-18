<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Métodos HTTP</title>
</head>
<body>

<h1>Métodos Suportados</h1>

<p>
<%= request.getAttribute("methods") %>
</p>

</body>
</html>