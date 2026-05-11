package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

import dao.TaskDAO;
import dao.TransactionManager;
import domain.Task;
import dto.TaskDTO;

public class TaskService {

	// TaskDAOのインスタンスを生成
	private TaskDAO taskDAO = new TaskDAO();

	// タスク一覧を取得する
	public List<Task> getTaskList(int userId) {
		Connection conn = null;
		TransactionManager tm = null;
		try {
			conn = taskDAO.getConnection();
			tm = new TransactionManager(conn);
			List<TaskDTO> dtoList = taskDAO.findTasksByUserId(conn, userId);
			tm.commit();
			// DTOからドメインモデルに変換
			return dtoList.stream()
					.map(Task::new) // ?
					.collect(Collectors.toList());
		} catch (SQLException e) {
			if (tm != null)
				tm.rollback();
			e.printStackTrace();
			return null;
		} finally {
			if (tm != null)
				tm.close();
		}
	}

	// 新しいタスクを追加する
	public int addTask(int userId, String title, Timestamp dueDate) {
		Connection conn = null;
		TransactionManager tm = null;
		try {
			conn = taskDAO.getConnection();
			tm = new TransactionManager(conn);
			// ドメインモデルを生成し、task.toDTO() でDTOに変換する
			Task task = new Task(userId, title, dueDate);
			TaskDTO dto = task.toDTO();

			int result = taskDAO.insert(conn, dto);
			tm.commit();
			return result;
		} catch (SQLException e) {
			if (tm != null)
				tm.rollback();
			e.printStackTrace();
			return 0;
		} finally {
			if (tm != null)
				tm.close();
		}
	}

	// タスクのステータスを切り替える
	public int toggleStatus(int taskId, int userId) {
		Connection conn = null;
		TransactionManager tm = null;
		try {
			conn = taskDAO.getConnection();
			tm = new TransactionManager(conn);
			// 現在のタスクの状態を取得
			TaskDTO currentTask = taskDAO.selectByTaskId(conn, taskId);
			if (currentTask == null || currentTask.getUserId() != userId) {
				// タスクが見つからない、またはユーザーIDが一致しない場合は処理を中止
				tm.rollback();
				return 0;
			}
			// ステータスを反転させる
			boolean newStatus = !currentTask.getStatus();
			int result = taskDAO.toggleStatus(conn, taskId, newStatus, userId); // ここにuserIdを追加
			tm.commit();
			return result;
		} catch (SQLException e) {
			if (tm != null)
				tm.rollback();
			e.printStackTrace();
			return 0;
		} finally {
			if (tm != null)
				tm.close();
		}
	}

	// タスクを削除する
	public int deleteTask(int taskId, int userId) {
		Connection conn = null;
		TransactionManager tm = null;
		try {
			conn = taskDAO.getConnection();
			tm = new TransactionManager(conn);
			int result = taskDAO.delete(conn, taskId, userId);
			tm.commit();
			return result;
		} catch (SQLException e) {
			if (tm != null)
				tm.rollback();
			e.printStackTrace();
			return 0;
		} finally {
			if (tm != null)
				tm.close();
		}
	}

	// タスクを更新する
	public boolean updateTask(Task task, int userId) {
		Connection conn = null;
		TransactionManager tm = null;
		try {
			conn = taskDAO.getConnection();
			tm = new TransactionManager(conn);
			// task.toDTO() を呼び出すことで、期限情報を含む完全なDTOをDAOに渡せる
			TaskDTO dto = task.toDTO();
			// DAOの更新メソッドを呼び出し
			int result = taskDAO.update(conn, dto, userId);
			tm.commit();
			return result > 0;
		} catch (SQLException e) {
			if (tm != null)
				tm.rollback();
			e.printStackTrace();
			return false;
		} finally {
			if (tm != null)
				tm.close();
		}
	}

	// TaskDAOを呼び出し、タスクIDとユーザーIDでタスクを取得するメソッド
	public Task getTask(int userId, int taskId) {
		Connection conn = null; // コネクション変数の定義
		try {
			conn = taskDAO.getConnection(); // コネクションを取得
			// タスクIDとユーザーIDの両方をDAOに渡して、自分のタスクだけを取得する
			TaskDTO dto = taskDAO.selectByIdAndUserId(conn, taskId, userId);

			// DTOがnullでなければ、ドメインモデルに変換して返す
			if (dto != null) {
				return new Task(dto);
			} else {
				return null;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			// finallyブロックでコネクションを確実に閉じる
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}
}