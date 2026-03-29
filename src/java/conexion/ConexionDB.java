package conexion;

import java.sql.*;

public class ConexionDB {
    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:33065/ensamble",
                "root",
                ""
            );
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }        
    }    
}
