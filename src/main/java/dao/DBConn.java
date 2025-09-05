package dao;

import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBConn {
	static Connection con_obj = null;

	public static Connection getConnection() {
		try {

			FileReader reader = new FileReader("DBConn.properties");
			Properties dbConnProperties = new Properties();
			dbConnProperties.load(reader);
			String url = dbConnProperties.getProperty("url");
			String username = dbConnProperties.getProperty("username");
			String password = dbConnProperties.getProperty("password");

			Class.forName("com.mysql.cj.jdbc.Driver");

			con_obj = DriverManager.getConnection(url, username, password);
			if (con_obj != null) {
				// System.out.println("db connection established");
			} else {
				// System.out.println("error in db connection");
			}
		} catch (Exception s) {
			s.printStackTrace();
		}
		return con_obj;
	}

}
