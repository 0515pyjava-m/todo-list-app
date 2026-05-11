<%@ page language="java" contentType="text/html; charset=UTF-8"
  pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>ホーム画面</title>
<link rel="stylesheet" type="text/css" href="/chap9/css/style.css" />
</head>

<body>
  <h1>ホーム画面</h1>
  <p style="text-align: right">${user.name}様ログイン中</p>
  <p style="text-align: right"><a href="/toDoList/logout">ログアウト</a></p>
  <h2>エヌ・ミニアプリ</h2>
  <p><a href="/toDoList/toDoList">To-Doリストを見る</a></p> 
  <p><a href="/toDoList/edit">メンバー情報の編集</a></p>
  <p><a href="/toDoList/delete">退会する方はこちら</a></p> 
</body>
</html>