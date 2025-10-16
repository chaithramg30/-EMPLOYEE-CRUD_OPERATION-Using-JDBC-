package CRUD_Operation;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	static Connection getConnection() throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");

		String url="jdbc:oracle:thin:@localhost:1521:orcl";
		String userName="Chaithra30";
		String passWord = "Chai2003";
		Connection conn = DriverManager.getConnection(url, userName, passWord);
		return conn;
		
	}

}

