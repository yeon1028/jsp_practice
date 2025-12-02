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
	<h1>Hello JSP World!!</h1>
	<!-- /brd => BoardController => 내부에서 /register 경로를 분기해서 처리 -->
	<h3><a href="/brd/register">게시판 글쓰기</a></h3>
	<h3><a href="/brd/list">게시판 리스트보기</a></h3>
	
	<c:if test="${ses.id eq null }">
		<h3><a href="/user/register">회원가입</a></h3>
		<div>
			<form action="/user/login" method="post">
				id: <input type="text" name="id" placeholder="아이디">
				pw: <input type="password" name="pw" placeholder="비밀번호">
				<button type="submit">로그인</button>
			</form>
		</div>
	</c:if>
	
	<div>
		<c:if test="${ses.id ne null }">
			Welcome! ${ses.id }(${ses.email })<br>
			마지막 접속일: ${ses.lastlogin }
			<h3><a href="/user/logout">로그아웃</a></h3>
			<h3><a href="/user/modify">회원정보수정</a></h3>
		</c:if>	
	</div>
	
	<script type="text/javascript">
		const login_msg = `<c:out value="${login_msg}" />`;
		if(login_msg == 'not User'){
			alert('로그인 정보가 없습니다.');
		}
		
		const update_msg = `<c:out value="${update_msg}" />`;
		if(update_msg == 'Success'){
			alert('회원정보가 수정되었습니다. 다시 로그인해주세요.');
		}
		
		const delete_msg = `<c:out value="${delete_msg}" />`;
		if(delete_msg == 'Success'){
			alert('회원탈퇴가 완료되었습니다.');
		}
	</script>
	
	
</body>
</html>