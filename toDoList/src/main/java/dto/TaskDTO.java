package dto;

import java.sql.Timestamp;

public class TaskDTO {
	private int taskId;
	private int userId;
	private String title;
	private boolean status;
	private Timestamp createdAt;
	private Timestamp dueDate;
	private String dueDateStr;

	// デフォル(引数を持たない)トコンストラクタ
	public TaskDTO() {
	}

	// コンストラクタ(引数を持つ)
	public TaskDTO(int userId, String title, Timestamp dueDate) {
		this.userId = userId;
		this.title = title;
		this.setDueDate(dueDate);
	}

	// すべてのフィールドを持つコンストラクタ
	public TaskDTO(int taskId, int userId, String title, boolean status, Timestamp createdAt, Timestamp dueDate) {
		this.taskId = taskId;
		this.userId = userId;
		this.title = title;
		this.status = status;
		this.createdAt = createdAt;
		this.setDueDate(dueDate);
	}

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

	public String getDueDateStr() {
		return dueDateStr;
	}

	public void setDueDateStr(String dueDateStr) {
		this.dueDateStr = dueDateStr;
	}
}