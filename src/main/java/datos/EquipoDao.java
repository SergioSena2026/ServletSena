package datos;

import dominio.Equipo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipoDao {
    private static final String SQL_SELECT = "SELECT * FROM equipos";
    private static final String SQL_SELECT_BY_ID = "SELECT * FROM equipos WHERE id=?";
    private static final String SQL_INSERT = "INSERT INTO equipos(marca, modelo, tipo, descripcion_falla) "
            + " VALUES(?, ?, ?, ?)";
    private static final String SQL_UPDATE = "UPDATE equipos SET marca=?, modelo=?, tipo=?, descripcion_falla=? " +
            "WHERE id=?";
    private static final String SQL_DELETE = "DELETE FROM equipos WHERE id=?";

    public List<Equipo> list() {
        List<Equipo> listar = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = Conexion.getConnetion();
            stmt = conn.prepareStatement(SQL_SELECT);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Equipo equipo = new Equipo();
                equipo.setMarca(rs.getString("marca"));
                equipo.setModelo(rs.getString("modelo"));
                equipo.setTipo(rs.getString("tipo"));
                equipo.setDescripcion_falla(rs.getString("descripcion_falla"));

                listar.add(equipo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            try {
                rs.close();
                stmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return listar;
    }

    public List<Equipo> listar() {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Equipo equipo = null;
        List<Equipo> equipos = new ArrayList<>();
        try {
            conn = Conexion.getConnetion();
            stmt = conn.prepareStatement(SQL_SELECT);
            rs = stmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String tipo = rs.getString("tipo");
                String descripcion_falla = rs.getString("descripcion_falla");

                equipo = new Equipo(id, marca, modelo, tipo, descripcion_falla);
                equipos.add(equipo);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return equipos;
    }

    public Equipo encontrar(Equipo equipos) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Equipo equipo = null; // Inicializamos en null para retornar null si no se encuentra

        try {
            conn = Conexion.getConnetion();
            stmt = conn.prepareStatement(SQL_SELECT_BY_ID);
            stmt.setInt(1, equipos.getId());
            rs = stmt.executeQuery();

            if (rs.next()) { // Verificamos si hay resultados
                int id = rs.getInt("id");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String tipo = rs.getString("tipo");
                String descripcion_falla = rs.getString("descripcion_falla");

                // Crear un nuevo objeto Equipo con los datos obtenidos
                equipo = new Equipo(id, marca,modelo,tipo,descripcion_falla);
            } else {
                System.out.println("No se encontró un equipo con ID: ");
            }

        } catch (SQLException ex) {
            System.out.println("Error al buscar equipo: " + ex.getMessage());
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return equipo; // Retorna el objeto encontrado o null si no se encontró
    }

    public int insertar(Equipo equipo) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnetion();
            stmt = conn.prepareStatement(SQL_INSERT);
            stmt.setString(1, equipo.getMarca());
            stmt.setString(2, equipo.getModelo());
            stmt.setString(3, equipo.getTipo());
            stmt.setString(4, equipo.getDescripcion_falla());

            rows = stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return rows;
    }

    public int actualizar(Equipo equipo) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnetion();
            stmt = conn.prepareStatement(SQL_UPDATE);
            stmt.setString(1, equipo.getMarca());
            stmt.setString(2, equipo.getModelo());
            stmt.setString(3, equipo.getTipo());
            stmt.setString(4, equipo.getDescripcion_falla());
            stmt.setInt(5, equipo.getId());

            rows = stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return rows;
    }

    public int eliminar(Equipo equipo) {
        if (equipo == null || equipo.getId() == 0) {
            throw new IllegalArgumentException("El objeto equipo es nulo o el ID no es válido.");
        }

        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;

        try {
            conn = Conexion.getConnetion();
            conn.setAutoCommit(false); // Se desactiva el auto-commit para mayor seguridad en transacciones

            stmt = conn.prepareStatement(SQL_DELETE);
            stmt.setInt(1, equipo.getId());

            rows = stmt.executeUpdate();
            conn.commit(); // Se confirma la eliminación

            System.out.println("Registro eliminado correctamente. Filas afectadas: " + rows);
        } catch (SQLException ex) {
            try {
                if (conn != null) {
                    conn.rollback(); // Se revierte la transacción en caso de error
                }
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace(System.out);
            }
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return rows;
    }
}
