package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import domain.Task; // Taskドメインモデルをインポート
import domain.User; // ← ⚠⚠⚠追加: session から user を取る場合に必要
import service.TaskService;
import validation.TaskValidation;

@WebServlet("/toDoList")
public class ToDoListController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private TaskService taskService = new TaskService();
	private TaskValidation taskValidation = new TaskValidation();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();

		// まず userId キーを探す（後方互換）
		User user = (User) session.getAttribute("user");
		Integer userId = (user != null) ? user.getUserId() : null;

		// ユーザーIDがない場合はログイン画面にリダイレクト
		if (userId == null) {
			response.sendRedirect(request.getContextPath() + "/jsp/login.jsp"); // ここでエラーを出した⚠(コンテキストパス＋"/jsp/login.jsp"がこのように正しく書けていなかった)
			return;
		}

		// DBからタスク一覧を取得
		List<Task> taskList = taskService.getTaskList(userId);
		request.setAttribute("taskList", taskList);

		// JSPへフォワード
		RequestDispatcher rd = request.getRequestDispatcher("/jsp/toDoList.jsp");
		rd.forward(request, response);
	}
}