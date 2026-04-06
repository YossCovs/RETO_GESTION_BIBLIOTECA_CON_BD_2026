/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;
import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author Solecito
 */
public class Conexion {
      public static Connection conectar() {
        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/biblioteca_bd"
                    + "";
            String user = "root";
            String pass = "";

            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Conectado a MySQL");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return con;
    }
}
