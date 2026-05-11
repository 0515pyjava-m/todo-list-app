package domain;

import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;

import dto.TaskDTO;

public class Task {

	private int taskId;
	private int userId;
	private String title;
	private boolean status;
	private Timestamp createdAt;
	private Timestamp dueDate;
	private String dueDateStr;

	// DTOからドメインオブジェクトを生成するコンストラクタ
	public Task(TaskDTO dto) {
		this.taskId = dto.getTaskId();
		this.userId = dto.getUserId();
		this.title = dto.getTitle();
		this.status = dto.getStatus();
		this.createdAt = dto.getCreatedAt();
		this.dueDate = dto.getDueDate();
		setDueDate(dueDate);

		// dueDateStrを生成する処理
		if (this.dueDate != null) {
			this.dueDateStr = this.dueDate.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
		} else {
			this.dueDateStr = "未設定";
		}
	}

	// 新しいタスク登録用コンストラクタ（ビジネスロジックを追加する場合はこちらを使用）
	public Task(int userId, String title, Timestamp dueDate) {
		this.userId = userId;
		this.title = title;
		this.status = false;
		this.setDueDate(dueDate);
	}

	// getter/setter
	public int getTaskId() {
		return taskId;
	}

	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public boolean getStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	public Timestamp getDueDate() {
		return dueDate;
	}

	public void setDueDate(Timestamp dueDate) {
		this.dueDate = dueDate;
	}

	// DTOに変換するメソッド
	public TaskDTO toDTO() {
		TaskDTO dto = new TaskDTO();
		dto.setTaskId(this.taskId);
		dto.setUserId(this.userId);
		dto.setTitle(this.title);
		dto.setStatus(this.status);
		dto.setCreatedAt(this.createdAt);
		dto.setDueDate(this.dueDate);

		return dto;
	}

	public String getDueDateStr() {
		return dueDateStr;
	}

	public void setDueDateStr() {
		this.dueDateStr = (getDueDate()).toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		;
	}
}