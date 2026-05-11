package controller;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime; // ✅ 【追加】LocalDateTimeをインポート
import java.time.format.DateTimeParseException; // ✅ 【追加】DateTimeParseExceptionをインポート

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import domain.Task;
import domain.User;
import service.TaskService;
import validation.TaskValidation; // ✅ 【追加】バリデーションクラスをインポート

@WebServlet("/editTask")
public class EditTaskController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final TaskService taskService = new TaskService();
	private final TaskValidation taskValidation = new TaskValidation();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    request.setCharacterEncoding("UTF-8");
		// ① セッションチェック
        HttpSession session = request.getSession();
		User user = (User) session.getAttribute("user");
        Integer userId = (user != null) ? user.getUserId() : null;
		if (userId == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}

		try {
			// 送信されたタスクIDと新しいタイトルを取得
			int taskId = Integer.parseInt(request.getParameter("taskId"));
			String newTitle = request.getParameter("title");
            String dueDateStr = request.getParameter("dueDate");
			
            // タイトルのバリデーション
            if (!taskValidation.validateTitle(newTitle)) {
                request.setAttribute("errorMessage", "タスク名が不正です。");
                request.getRequestDispatcher("/jsp/editTask.jsp").forward(request, response);
                return;
            }
			
			// タスクをデータベースから取得
			Task task = taskService.getTask(userId, taskId);
			
			if (task == null) {
				// 存在しないタスクIDの場合、タスク一覧に戻す
				response.sendRedirect(request.getContextPath() + "/toDoList");
				return;
			}
			
            // 期限の文字列をLocalDateTime経由でTimestampに変換
            Timestamp newDueDate = null;
            if (dueDateStr != null && !dueDateStr.isEmpty()) {
                try {
                    // String → LocalDateTimeに変換
                    LocalDateTime localDateTime = LocalDateTime.parse(dueDateStr);
                    // LocalDateTime → Timestampに変換
                    newDueDate = Timestamp.valueOf(localDateTime);
                } catch (DateTimeParseException e) {
                    // 日時形式が不正な場合の例外処理
                    request.setAttribute("errorMessage", "期限の日時形式が不正です。");
                    request.getRequestDispatcher("/jsp/editTask.jsp").forward(request, response);
                    return;
                }
            }
			
			task.setTitle(newTitle); // タスクのタイトルを更新
            task.setDueDate(newDueDate); // 期限
			
			// データベースの更新処理を実行
			boolean success = taskService.updateTask(task, userId);
			
			if (success) {
				session.setAttribute("successMessage", "タスクが正常に更新されました。");
			} else {
				session.setAttribute("errorMessage", "タスクの更新に失敗しました。");
			}
			
			// タスク一覧画面にリダイレクト
			response.sendRedirect(request.getContextPath() + "/toDoList");
			
		} catch (NumberFormatException e) {
			e.printStackTrace();
			session.setAttribute("errorMessage", "タスクIDが不正です。");
			response.sendRedirect(request.getContextPath() + "/toDoList");
		}
	}
}