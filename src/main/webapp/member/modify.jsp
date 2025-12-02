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
<h1>회원정보 수정 페이지</h1>
<form action="/user/update" method="post">
	아이디: <input type="text" name="id" value="${ses.id }" placeholder="아이디 입력" readonly="readonly"> <br>
	비밀번호: <input type="password" name="pw" placeholder="비밀번호 입력"> <br>
	이메일: <input type="text" name="email" value="${ses.email }" placeholder="이메일 입력"> <br>
	휴대전화: <input type="text" name="phone" value="${ses.phone }" placeholder="핸드폰번호 입력"> <br>
	가입 날짜: <input type="text" name="regdate" value="${ses.regdate }" readonly="readonly"> <br>
	수정 날짜: <input type="text" name="lastlogin" value="${ses.lastlogin }" readonly="readonly"> <br>
	<button type="submit">수정</button>
</form>
<a href="/user/delete"><button>회원탈퇴</button></a>

<script type="text/javascript">
	const update_msg = `<c:out value="${update_msg}" />`;
	if(update_msg == 'Fail'){
		alert('회원정보 수정에 실패했습니다. 다시 시도해주세요.');
	}
	
	const delete_msg = `<c:out value="${delete_msg}" />`;
	if(delete_msg == 'Fail'){
		alert('회원탈퇴에 실패했습니다. 다시 시도해주세요.');
	}	
</script>



</body>
</html>