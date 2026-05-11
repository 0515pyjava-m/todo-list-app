package controller;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime; // ✅ 【追加】LocalDateTimeをインポート
import java.time.format.DateTimeParseException; //20250901

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import domain.User;
import service.TaskService;
import validation.TaskValidation;

@WebServlet("/addTask")
public class AddTaskController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private TaskService taskService = new TaskService();
	private TaskValidation taskValidation = new TaskValidation();
	
    @Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		// セッションスコープ
		HttpSession session = request.getSession();
		
        // ログインユーザーの取得。セッションからUserオブジェクトを取得し、userIdを取得
		User user = (User) session.getAttribute("user");
        Integer userId = (user != null) ? user.getUserId() : null;

		// ユーザーIDがない場合はログイン画面にリダイレクト
		if (userId == null) {
			response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
			return;
		}
		
        // フォームの入力値、このパラメータの値を取得(get)
		String title = request.getParameter("title");
		String dueDateStr = request.getParameter("dueDate"); // この行は今後の機能拡張用です20250827

		// タイトルのバリデーション
		if (taskValidation.validateTitle(title)) {
			Timestamp dueTimestamp = null;
            if (dueDateStr != null && !dueDateStr.isEmpty()) { // ← nullや空文字列の場合は処理しない
                try {
                    // String → LocalDateTime → Timestampの順に変換
                    LocalDateTime localDateTime = LocalDateTime.parse(dueDateStr);
                    dueTimestamp = Timestamp.valueOf(localDateTime);
                } catch (DateTimeParseException e) {
                    // 日時形式が不正な場合の例外処理
                    request.setAttribute("errorMessage", "期限の日時形式が不正です。");
                    request.getRequestDispatcher("/jsp/toDoList.jsp").forward(request, response);
                    return;
                }
            }
			// サービス層を呼び出してタスクを追加する（期限情報も渡す）
			taskService.addTask(userId, title, dueTimestamp);
		} else {
			// バリデーション失敗の場合、エラーメッセージをセットして元の画面に戻す
			request.setAttribute("errorMessage", "タスク名が不正です。");
			request.getRequestDispatcher("/jsp/toDoList.jsp").forward(request, response);
			return;
		}

		// PRG（Post/Redirect/Get）パターンにより、タスク一覧画面にリダイレクト
		response.sendRedirect(request.getContextPath() + "/toDoList");
	}
}