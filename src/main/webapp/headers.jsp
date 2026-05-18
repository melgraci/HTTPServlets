<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.HashMap" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Headers</title>
</head>
<body>

<h1>Cabeçalhos HTTP</h1>

<%
HashMap<String, String> headers =
(HashMap<String, String>)
request.getAttribute("headers");

for(String nome : headers.keySet()) {
%>

<p>
<b><%= nome %>:</b>
<%= headers.get(nome) %>
</p>

<%
}
%>

<hr>

<p>
IP:
<%= request.getAttribute("ip") %>
</p>

<p>
HTTP:
<%= request.getAttribute("httpVersion") %>
</p>

</body>
</html>