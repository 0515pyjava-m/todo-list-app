package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dto.UserDTO;

// データベース担当者
public class UserDAO extends BaseDAO {

	public UserDTO selectByLoginId(String LoginId) {
		UserDTO dto = null;

		//データベースへ接続
		Connection conn = getConnection();

		try {
			//引数で受け取った変数LoginIdで検索
			PreparedStatement ps = conn.prepareStatement("SELECT * FROM todolist_users WHERE login_id = ?");
			ps.setString(1, LoginId);
			ResultSet rs = ps.executeQuery();

			//検索にヒットしたデータがあればDTOに格納
			if (rs.next()) {
				dto = new UserDTO();
				dto.setUserId(rs.getInt(1));
				dto.setLoginId(rs.getString(2));
				dto.setPassword(rs.getString(3));
				dto.setName(rs.getString(4));
				dto.setCreatedAt(rs.getTimestamp(5));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dto;
	}

	public int insert(UserDTO dto) {
		int result = 0;

		Connection conn = getConnection();

		TransactionManager tm = new TransactionManager(conn);

		try {
			PreparedStatement ps = conn
					.prepareStatement("INSERT INTO todolist_users(login_id, password, name) VALUES(?, ?, ?)");
			ps.setString(1, dto.getLoginId());
			ps.setString(2, dto.getPassword());
			ps.setString(3, dto.getName());
			result = ps.executeUpdate();
			tm.commit();
		} catch (SQLException e) {
			tm.rollback();
			e.printStackTrace();
		}
		tm.close();
		return result;
	}

	public int edit(UserDTO dto) {
		int result = 0;

		Connection conn = getConnection();

		TransactionManager tm = new TransactionManager(conn);

		try {
			PreparedStatement ps = conn
					.prepareStatement("UPDATE todolist_users SET password = ?, name = ? WHERE login_id = ?");
			ps.setString(1, dto.getPassword());
			ps.setString(2, dto.getName());
			ps.setString(3, dto.getLoginId());
			result = ps.executeUpdate();
			tm.commit();
		} catch (SQLException e) {
			tm.rollback();
			e.printStackTrace();
		}
		tm.close();
		return result;
	}

	public int delete(UserDTO dto) {
		int result = 0;

		Connection conn = getConnection();

		TransactionManager tm = new TransactionManager(conn);

		try {
			PreparedStatement ps = conn.prepareStatement("DELETE FROM todolist_users WHERE login_id = ?");
			ps.setString(1, dto.getLoginId());
			result = ps.executeUpdate();
			tm.commit();
		} catch (SQLException e) {
			tm.rollback();
			e.printStackTrace();
		}
		tm.close();
		return result;
	}
}