package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BaseDAO {

	final String DB_URL = "jdbc:postgresql://localhost:5432/postgres";
	final String DB_USER = "postgres";
	final String DB_PASSWORD = "password";

	//データベース接続を実行するメソッド。既に接続がある場合はそれを返す。
	public Connection getConnection() {

		try {
			Class.forName("org.postgresql.Driver");
			return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
}