<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>タスクを編集</title>
</head>

<body>
	<h1>タスクを編集</h1>

	<!-- エラーメッセージ -->
	<c:if test="${not empty errorMessage}">
		<p style="color: red;">${errorMessage}</p>
	</c:if>

	<!-- 編集前の表示（安全に出力） -->
	<!-- c:out とは？ -->
	<p>
		編集前：<strong><c:out value="${task.title}" /></strong>
	</p>

	<!-- updateTask, タスクのIDを隠しフィールドで正しく送信, タスク名をc:outで安全に表示 -->
	<form action="${pageContext.request.contextPath}/editTask"
		method="post">
		<!-- updateTaskをeditTaskに変更した -->
		<input type="hidden" name="taskId" value="${task.taskId}"> <label>タスク名</label><br>
		<input type="text" name="title" value="<c:out value='${task.title}'/>"
			maxlength="100" required autofocus><br> <label
			for="dueDate">期限</label><br> <input type="datetime-local"
			id="dueDate" name="dueDate"
			<c:if test="${not empty task.dueDate}">
            value="<fmt:formatDate value="${task.dueDate}" pattern="yyyy-MM-dd'T'HH:mm" />"
        </c:if>><br>

		<div style="margin-top: 10px;">
			<button type="submit">保存</button>
			<!-- ここを必ず一覧へ戻すURLにする（contextPathを付ける） -->
			<a href="${pageContext.request.contextPath}/toDoList">キャンセル（一覧に戻る）</a>
		</div>
	</form>
</body>

</html>