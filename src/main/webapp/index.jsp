<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulário</title>
</head>
<body>

<h1>Enviar Dados</h1>

<form action="request-body" method="post">

    Nome:
    <input type="text" name="nome">

    <br><br>

    Email:
    <input type="email" name="email">

    <br><br>

    Mensagem:
    <textarea name="mensagem"></textarea>

    <br><br>

    <button type="submit">
        Enviar
    </button>

</form>

</body>
</html>