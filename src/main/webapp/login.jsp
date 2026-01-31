<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>welcome to this world </title>

</head>
<body>
<h1>Login</h1>
${SPRING_SECURITY_LAST_EXCEPTION.message}
<form method="POST" action="/login">
    <table>
        <tr>
            <td>User:</td>
            <td><input type='text' name='Username' value=''></td>
        </tr>
        <tr>
            <td>Password:</td>
            <td><input type='password' name='Password' value=''></td>
        </tr>
        <tr>
            <td><input name="submit" type="submit" value="submit"></td>
        </tr>
    </table>
</form>

</form>
</body>
</html>