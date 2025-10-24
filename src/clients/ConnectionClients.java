package clients;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionClients {
	
	Connection cn;
	
	public ConnectionClients() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			cn = (Connection) DriverManager.getConnection("jdbc:mysql://localhost/livre","root","");
			System.out.println("Connection Etablie");
		}
		catch (Exception e) {
			System.out.println("Erreur de connection");
			e.printStackTrace();
		}
	}
	
	public Connection maConnection () {
		return cn;
	}

}
