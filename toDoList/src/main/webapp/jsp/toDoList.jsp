<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!-- フォーマットで使用 -->
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>My Simple To-Do List</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css" />
</head>

<body>
	<h1>My Simple To-Do List</h1>

	<!-- エラーメッセージ -->
	<c:if test="${not empty errorMessage}">
		<p style="color: red;">${errorMessage}</p>
	</c:if>

	<h2>タスクを追加</h2>
	<form action="addTask" method="post">
		<input type="text" name="title" placeholder="タスク名を入力" required>
		<input type="datetime-local" name="dueDate">
		<button type="submit">追加</button>
	</form>

	<hr>

	<h2>タスク一覧</h2>
	<table border="1">
		<thead>
			<tr>
				<!-- ① -->
				<th>完了</th>
				<!-- ② -->
				<th>タスク名</th>
				<!-- ③ -->
				<th>期限</th>
				<!-- ④ -->
				<th>操作</th>
			</tr>
		</thead>

		<tbody>
			<c:forEach var="task" items="${taskList}">
				<tr>
					<!-- ①完了チェック -->
					<td>
						<form action="<%=request.getContextPath()%>/toggleTask"
							method="post">
							<input type="hidden" name="taskId" value="${task.taskId}">
							<!-- booleanの反転 -->
							<input type="hidden" name="status" value="${not task.status}">
							<input type="checkbox" onChange="this.form.submit()"
								<c:if test='${task.status}'>checked</c:if>>
						</form>
					</td>
					<!-- ②タスク名 -->
					<td><span
						class="<c:if test='${task.status}'>completed-task</c:if>">
							${task.title} </span></td>
					<!-- ③期限 -->
					<td>${empty task.dueDateStr ? '未設定' : task.dueDateStr}</td>
					<!-- ④操作 -->
					<td><a
						href="<%= request.getContextPath() %>/editPreTask?taskId=${task.taskId}">編集</a>
						<form action="<%=request.getContextPath()%>/deleteTask"
							method="post" style="display: inline;">
							<input type="hidden" name="taskId" value="${task.taskId}">
							<button type="submit">削除</button>
						</form></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
	<p>
		<a href="<%=request.getContextPath()%>/jsp/home.jsp">ホーム画面に戻る</a>
	</p>
</body>

</html>