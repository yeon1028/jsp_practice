<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>회원가입 페이지</h1>
<form action="/user/insert" method="post">
	id: <input type="text" name="id" placeholder="아이디 입력"> <br>
	pw: <input type="password" name="pw" placeholder="비밀번호 입력"> <br>
	email: <input type="text" name="email" placeholder="이메일 입력"> <br>
	phone: <input type="text" name="phone" placeholder="핸드폰번호 입력"> <br>
	<button type="submit">회원가입</button>
</form>
</body>
</html>