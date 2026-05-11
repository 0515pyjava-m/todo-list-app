package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import domain.Task;
import domain.User; // Userクラスをインポート
import service.TaskService;

@WebServlet("/editPreTask")
public class EditTaskPreController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // ① セッションチェック
        HttpSession session = request.getSession();
		User user = (User) session.getAttribute("user");
        Integer userId = (user != null) ? user.getUserId() : null; // 変更20250825、⚠いつもここ書き直してる！
		
		if (userId == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}
		
		try {
			// request.getParameter("taskId")を使って、どのタスクを編集するかの情報を受け取ります。
			int taskId = Integer.parseInt(request.getParameter("taskId"));
			
			TaskService taskService = new TaskService();
			Task task = taskService.getTask(userId, taskId);
			
			if (task == null) {
				response.sendRedirect(request.getContextPath() + "/toDoList");
				return;
			}
			
			request.setAttribute("task", task);
			request.getRequestDispatcher("/jsp/editTask.jsp").forward(request, response);
			
		} catch (NumberFormatException e) {
			e.printStackTrace();
			response.sendRedirect(request.getContextPath() + "/toDoList");
		}
	}
}