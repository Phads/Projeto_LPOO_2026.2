package view;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConexaoBD {
	
	private static final String URL = "jdbc:mariadb://localhost:3306/sepdec_base";
	private static final String USUARIO = "root";
	private static final String SENHA = "";
	
	public static Connection conectar() throws SQLException {
	    return DriverManager.getConnection(URL, USUARIO, SENHA);
	}

}
