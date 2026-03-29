package dao;

import conexion.ConexionDB;
import modelo.Operario;
import java.sql.*;
import java.util.*;

public class OperarioDAO {

    public void insertar(Operario op) {
        try (Connection conn = ConexionDB.conectar()) {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO operario(nombre, turno) VALUES (?, ?)"
            );
            ps.setString(1, op.getNombre());
            ps.setString(2, op.getTurno());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Operario> listar() {
        List<Operario> lista = new ArrayList<>();
        try (Connection conn = ConexionDB.conectar()) {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM operario");
            while (rs.next()) {
                lista.add(new Operario(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("turno")
                ));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }

    public void eliminar(int id) {
    try (Connection conn = ConexionDB.conectar()) {
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM operario WHERE id=?"
        );
        ps.setInt(1, id);
        ps.executeUpdate();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}

public Operario obtener(int id) {
    try (Connection conn = ConexionDB.conectar()) {
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM operario WHERE id=?"
        );
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Operario(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("turno")
            );
        }
    } catch (Exception e) {}
    return null;
}

public void actualizar(Operario op) {
    try (Connection conn = ConexionDB.conectar()) {
        PreparedStatement ps = conn.prepareStatement(
            "UPDATE operario SET nombre=?, turno=? WHERE id=?"
        );
        ps.setString(1, op.getNombre());
        ps.setString(2, op.getTurno());
        ps.setInt(3, op.getId());
        ps.executeUpdate();
    } catch (Exception e) {}
}
}
