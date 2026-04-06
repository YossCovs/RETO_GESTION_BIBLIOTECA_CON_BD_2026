/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

import java.sql.*;

/**
 *
 * @author Solecito
 */
public class Biblioteca {

    Connection con;

    public Biblioteca() {
        con = Conexion.conectar();
    }

    public void agregarLibro(String titulo, String autor) {
        try {
            String sql = "INSERT INTO libros (titulo, autor) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, titulo);
            ps.setString(2, autor);
            ps.executeUpdate();

            System.out.println("Libro agregado");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void eliminarLibro(String titulo) {
        try {
            String sql = "DELETE FROM libros WHERE titulo=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, titulo);
            ps.executeUpdate();

            System.out.println("Libro eliminado");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public String listarLibros() {
        String lista = "";

        try {
            String sql = "SELECT * FROM libros";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                lista += rs.getInt("id") + " - "
                        + rs.getString("titulo") + " - "
                        + rs.getString("autor") + "\n";
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public boolean buscarLibro(String titulo) {
        try {
            String sql = "SELECT * FROM libros WHERE titulo=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, titulo);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }
}
