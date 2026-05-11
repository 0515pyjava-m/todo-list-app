package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import domain.User;
import service.TaskService;

@WebServlet("/deleteTask")
public class DeleteTaskController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // ① セッションからログイン中のユーザーIDを取得する
        HttpSession session = request.getSession();
		User user = (User) session.getAttribute("user");
        Integer userId = (user != null) ? user.getUserId() : null;
        
        // ② ログインしていない場合、処理を中断してログイン画面に飛ばす
        if (userId == null) {
            response.sendRedirect("/jsp/login.jsp");
            return;
        }

        // ③ JSPから送られてきた「taskId」を取得する
        String taskIdStr = request.getParameter("taskId");
        
        // ④ taskIdがちゃんとあるか確認し、処理を続ける
        if (taskIdStr != null && !taskIdStr.isEmpty()) {
            try {
                int taskId = Integer.parseInt(taskIdStr);
                TaskService taskService = new TaskService();
                // ⑤ userIdを引数に加えて、安全にタスクを削除する
                taskService.deleteTask(taskId, userId.intValue());
                // ⑥ 処理が終わったら、タスク一覧画面にリダイレクトする
                response.sendRedirect("toDoList");
            } catch (NumberFormatException e) {
                // taskIdが数字じゃなかった場合のエラー処理
                e.printStackTrace();
                response.sendRedirect("/jsp/error.jsp");
            }
        } else {
            // taskIdがそもそも送られてこなかった場合
            response.sendRedirect("/jsp/error.jsp");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}