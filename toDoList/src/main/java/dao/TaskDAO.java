package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.TaskDTO;

public class TaskDAO extends BaseDAO {

    // タスク一覧を取得
    public List<TaskDTO> findTasksByUserId(Connection conn, int userId) throws SQLException {
        List<TaskDTO> taskList = new ArrayList<>();
        String sql = "SELECT task_id, user_id, title, status, created_at, due_date FROM todolist_tasks WHERE user_id = ? ORDER BY created_at DESC"; //

        try (PreparedStatement ps = conn.prepareStatement(sql)) { // catchなし?
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TaskDTO dto = new TaskDTO();
                    dto.setTaskId(rs.getInt("task_id"));
                    dto.setUserId(rs.getInt("user_id"));
                    dto.setTitle(rs.getString("title"));
                    dto.setStatus(rs.getBoolean("status"));
                    dto.setCreatedAt(rs.getTimestamp("created_at"));
                    dto.setDueDate(rs.getTimestamp("due_date"));
                    taskList.add(dto);
                }
            }
        }
        return taskList;
    }

    // 新しいタスクを追加
    public int insert(Connection conn, TaskDTO dto) throws SQLException {
        String sql = "INSERT INTO todolist_tasks(user_id, title, status, due_date) VALUES(?, ?, ?, ?)";
        int result = 0;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dto.getUserId());
            ps.setString(2, dto.getTitle());
            ps.setBoolean(3, dto.getStatus());
            ps.setTimestamp(4, dto.getDueDate());
            result = ps.executeUpdate();
        }
        return result;
    }
    
    // タスクのステータスを切り替え(タスクの完了・未完了を切り替える機能で使用される)
    public int toggleStatus(Connection conn, int taskId, boolean status, int userId) throws SQLException {
        String sql = "UPDATE todolist_tasks SET status = ? WHERE task_id = ? AND user_id = ?";
        int result = 0;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, status);
            ps.setInt(2, taskId);
            ps.setInt(3, userId);
            result = ps.executeUpdate();
        }
        return result;
    }

    // タスクを削除
    public int delete(Connection conn, int taskId, int userId) throws SQLException {
        String sql = "DELETE FROM todolist_tasks WHERE task_id = ? AND user_id = ?";
        int result = 0;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            ps.setInt(2, userId);
            result = ps.executeUpdate();
        }
        return result;
    }
    
    public int update(Connection conn, TaskDTO dto, int userId) throws SQLException {
        String sql = "UPDATE todolist_tasks SET title = ?, status = ?, due_date = ? WHERE task_id = ? AND user_id = ?";
        int result = 0;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dto.getTitle());
            ps.setBoolean(2, dto.getStatus());
            ps.setTimestamp(3, dto.getDueDate());
            ps.setInt(4, dto.getTaskId());
            ps.setInt(5, userId);
            result = ps.executeUpdate();
        }
        return result;
    }
    
    public TaskDTO selectByIdAndUserId(Connection conn, int taskId, int userId) throws SQLException {
        TaskDTO dto = null;
        String sql = "SELECT * FROM todolist_tasks WHERE task_id = ? AND user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    dto = new TaskDTO();
                    dto.setTaskId(rs.getInt("task_id"));
                    dto.setUserId(rs.getInt("user_id"));
                    dto.setTitle(rs.getString("title"));
                    dto.setStatus(rs.getBoolean("status"));
                    dto.setCreatedAt(rs.getTimestamp("created_at"));
                    dto.setDueDate(rs.getTimestamp("due_date")); // ✅ 【追加】ResultSetからdue_dateを取得してDTOにセット
                }
            }
        }
        return dto;
    }
    
    // タスクIDでタスクを取得(selectBy...)
    public TaskDTO selectByTaskId(Connection conn, int taskId) throws SQLException {
        TaskDTO dto = null;
        String sql = "SELECT task_id, user_id, title, status, created_at, due_date FROM todolist_tasks WHERE task_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            try (ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    dto = new TaskDTO();
                    dto.setTaskId(rs.getInt("task_id"));
                    dto.setUserId(rs.getInt("user_id"));
                    dto.setTitle(rs.getString("title"));
                    dto.setStatus(rs.getBoolean("status")); // ★修正済み
                    dto.setCreatedAt(rs.getTimestamp("created_at"));
                    dto.setDueDate(rs.getTimestamp("due_date")); // ✅ 【追加】ResultSetからdue_dateを取得してDTOにセット
                }
            }
        }
        return dto;
    }
}