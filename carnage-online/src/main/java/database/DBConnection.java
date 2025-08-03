package database;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {
	
	 private static final String DB_URL="jdbc;MYSQL://127.0.0.1:3306/product";
	 private static final String DB_USER="root";
	 private static final String DB_Paasword="";
	 
	 
	 private static DBConnection instance;
	 private static Connection connection;

	 private DBConnection() {
		 try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 this.connection=DriverManager.getConnection("jdbc;MYSQL://127.0.0.1:3306","root","");
		 } catch (ClassNotFoundException | SQLException e) {
				e.printStackTrace();
			}
	 }
		public static DBConnection getInstance() {
			if (instance == null) {
				synchronized (DBConnection.class) {
					if (instance == null) {
						instance = new DBConnection();
					}

				}
			}
			return instance;
		}

		public Connection getConnection() {
			return connection;
		}
	}

