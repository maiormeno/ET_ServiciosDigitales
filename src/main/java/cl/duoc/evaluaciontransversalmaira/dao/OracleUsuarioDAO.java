package cl.duoc.evaluaciontransversalmaira.dao;

import cl.duoc.evaluaciontransversalmaira.conexion.ConexionBD;
import cl.duoc.evaluaciontransversalmaira.model.Componente;
import cl.duoc.evaluaciontransversalmaira.model.Computador;
import cl.duoc.evaluaciontransversalmaira.model.Periferico;
import cl.duoc.evaluaciontransversalmaira.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OracleUsuarioDAO implements UsuarioDAO{

    private static final String SELECT_ALL = "SELECT * FROM USUARIO";
    private static final String INSERT = "INSERT INTO USUARIO (RUN_USUARIO, PNOMBRE_USUARIO, PAPELLIDO_USUARIO, COR_INST_USUARIO) VALUES (?, ?, ?, ?)";
    private static final String UPDATE = "UPDATE USUARIO SET RUN_USUARIO = ?, PNOMBRE_USUARIO = ?, PAPELLIDO_USUARIO = ?, COR_INST_USUARIO = ? WHERE id = ?";
    private static final String DELETE = "DELETE FROM USUARIO WHERE id = ?";



    @Override
    public List<Usuario> obtenerTodos() throws PersistenciaException {
        ArrayList<Usuario> usuarios = new ArrayList<>();

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(SELECT_ALL);) {

            ResultSet rs = ps.executeQuery(); while (rs.next()) {
                String run = rs.getString("RUN_USUARIO");
                String pnombre = rs.getString("PNOMBRE_USUARIO");
                String papellido = rs.getString("PAPELLIDO_USUARIO");
                String correo = rs.getString("COR_INST_USUARIO");

                usuarios.add(new Usuario(run, pnombre, papellido, correo));
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener usuario: " + e.getMessage());
        }

        return usuarios;
    }

    @Override
    public void insertar(Usuario usuario) throws PersistenciaException {

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(INSERT);
        ) {
            ps.setString(1,usuario.getRun());
            ps.setString(2,usuario.getPnombre());
            ps.setString(3,usuario.getPapellido());
            ps.setString(4,usuario.getCorreoInst());


            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar usuario: " + e.getMessage());
        }

    }

    @Override
    public void actualizar(Usuario usuario) throws PersistenciaException {

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(UPDATE);
        ) {
            ps.setString(1,usuario.getRun());
            ps.setString(2,usuario.getPnombre());
            ps.setString(3,usuario.getPapellido());
            ps.setString(4,usuario.getCorreoInst());


            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar usuario: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String run) throws PersistenciaException {

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(DELETE);
        ) {
            ps.setString(1, run);

            ps.executeUpdate();


        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar usuario: " + e.getMessage(), e);
        }
    }
}