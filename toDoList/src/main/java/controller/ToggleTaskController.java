package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession; // ← セッションを使うためのimport

import domain.User;
import service.TaskService;

@WebServlet("/toggleTask")
public class ToggleTaskController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
		User user = (User) session.getAttribute("user");
        Integer userId = (user != null) ? user.getUserId() : null;

        // ログインしていない場合、処理を中断してログイン画面に飛ばす
        if (userId == null) {
            response.sendRedirect("/jsp/login.jsp"); 
            return;
        }

        // JSPから送られてきた「taskId」を取得する
        String taskIdStr = request.getParameter("taskId");
        
        // taskIdがちゃんとあるか確認する
        if (taskIdStr != null && !taskIdStr.isEmpty()) {
            try {
                int taskId = Integer.parseInt(taskIdStr);
                TaskService taskService = new TaskService();
                taskService.toggleStatus(taskId, userId.intValue());
                // 処理が終わったら、タスク一覧画面にリダイレクトする
                response.sendRedirect("toDoList");
            } catch (NumberFormatException e) {
                // taskIdが数字じゃなかった場合のエラー処理
                e.printStackTrace();
                response.sendRedirect("error.jsp"); 
            }
        } else {
            // taskIdがそもそも送られてこなかった場合
            response.sendRedirect("error.jsp"); 
        }
    }
}