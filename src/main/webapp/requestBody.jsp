<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dados Recebidos</title>
</head>
<body>

<h1>Dados Recebidos</h1>

<p>
Nome:
<%= request.getAttribute("nome") %>
</p>

<p>
Email:
<%= request.getAttribute("email") %>
</p>

<p>
Mensagem:
<%= request.getAttribute("mensagem") %>
</p>

</body>
</html>