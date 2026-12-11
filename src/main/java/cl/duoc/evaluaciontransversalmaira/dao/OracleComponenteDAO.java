package cl.duoc.evaluaciontransversalmaira.dao;

import cl.duoc.evaluaciontransversalmaira.conexion.ConexionBD;
import cl.duoc.evaluaciontransversalmaira.model.Componente;
import cl.duoc.evaluaciontransversalmaira.model.Computador;
import cl.duoc.evaluaciontransversalmaira.model.Periferico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OracleComponenteDAO implements ComponenteDAO {

    private static final String SELECT_ALL =
            "SELECT c.ID_COMPONENTE, c.TIPO_COMPONENTE, c.NOM_COMPONENTE, c.MAR_COMPONENTE, c.DUR_HOR_COMPONENTE, c.ESTADO_COMPONENTE, " +
                    "u.RUN_USUARIO, u.PNOMBRE_USUARIO, u.PAPELLIDO_USUARIO, u.COR_INST_USUARIO, " +
                    "pc.TIPO_COMPUTADOR, pc.RAM_COMPUTADOR, " +
                    "pe.TIPO_PERIFERICO, pe.CON_PERIFERICO " +
            "FROM COMPONENTE c " +
            "INNER JOIN USUARIO u ON c.USUARIO_RUN_USUARIO = u.RUN_USUARIO " +
            "LEFT JOIN COMPUTADOR pc ON c.ID_COMPONENTE = pc.ID_COMPONENTE " +
            "LEFT JOIN PERIFERICO pe ON c.ID_COMPONENTE = pe.ID_COMPONENTE " +
            "ORDER BY c.ID_COMPONENTE";
    private static final String INSERT_COMPONENTE = "INSERT INTO COMPONENTE (ID_COMPONENTE, TIPO_COMPONENTE, NOM_COMPONENTE, MAR_COMPONENTE, DUR_HOR_COMPONENTE, ESTADO_COMPONENTE, USUARIO_RUN_USUARIO) VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String INSERT_COMPUTADOR = "INSERT INTO COMPUTADOR (ID_COMPONENTE, TIPO_COMPUTADOR, RAM_COMPUTADOR) VALUES (?, ?, ?)";
    private static final String INSERT_PERIFERICO = "INSERT INTO PERIFERICO (ID_COMPONENTE, TIPO_PERIFERICO, CON_PERIFERICO) VALUES (?, ?, ?)";
    private static final String UPDATE_COMPONENTE = "UPDATE COMPONENTE SET NOM_COMPONENTE = ?, MAR_COMPONENTE = ?, DUR_HOR_COMPONENTE = ?, ESTADO_COMPONENTE = ?, USUARIO_RUN_USUARIO = ? WHERE ID_COMPONENTE = ?";
    private static final String UPDATE_COMPUTADOR = "UPDATE COMPUTADOR SET TIPO_COMPUTADOR = ?, RAM_COMPUTADOR = ? WHERE ID_COMPONENTE = ?";
    private static final String UPDATE_PERIFERICO = "UPDATE PERIFERICO SET TIPO_PERIFERICO = ?, CON_PERIFERICO = ? WHERE ID_COMPONENTE = ?";
    private static final String DELETE = "DELETE FROM COMPONENTE WHERE ID_COMPONENTE = ?";

    public OracleComponenteDAO() {}

    @Override
    public List<Componente> obtenerTodos() throws PersistenciaException {
        ArrayList<Componente> componentes = new ArrayList<>();

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(SELECT_ALL);) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                componentes.add(ComponenteMapper.mapear(rs));
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener componente: " + e.getMessage());
        }

        return componentes;
    }

    @Override
    public void insertar(Componente componente) throws PersistenciaException {
        String sqlSubclase = (componente instanceof Computador) ? INSERT_COMPUTADOR : INSERT_PERIFERICO;

        try (Connection con = ConexionBD.getConnection()) {
            con.setAutoCommit(false);

             try (PreparedStatement psComp = con.prepareStatement(INSERT_COMPONENTE);
             PreparedStatement psSubclase = con.prepareStatement(sqlSubclase)) {

                 psComp.setString(1, componente.getId());
                 psComp.setString(2, componente.getTipo());
                 psComp.setString(3, componente.getNombre());
                 psComp.setString(4, componente.getMarca());
                 psComp.setInt(5, componente.getDuracionHoras());
                 psComp.setString(6, componente.getEstado().toString());
                 psComp.setString(7, componente.getUsuario().getRun());
                 psComp.executeUpdate();

                 psSubclase.setString(1, componente.getId());
                 if (componente instanceof Computador pc) {
                     psSubclase.setString(2, pc.getTipoComputador());
                     psSubclase.setInt(3, pc.getRam());
                 } else if (componente instanceof Periferico pe) {
                     psSubclase.setString(2, pe.getTipoPeriferico());
                     psSubclase.setString(3, pe.getConexion());

                 }
                 psSubclase.executeUpdate();

                 con.commit();

             } catch (SQLException e) {
                 con.rollback();
                 throw e;
             }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar componente: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Componente componente) throws PersistenciaException {
        String sqlSubclase = (componente instanceof Computador) ? UPDATE_COMPUTADOR : UPDATE_PERIFERICO;

        try (Connection con = ConexionBD.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement psComp = con.prepareStatement(UPDATE_COMPONENTE);
                 PreparedStatement psSubclase = con.prepareStatement(sqlSubclase)) {

                psComp.setString(1, componente.getNombre());
                psComp.setString(2, componente.getMarca());
                psComp.setInt(3, componente.getDuracionHoras());
                psComp.setString(4, componente.getEstado().toString());
                psComp.setString(5, componente.getUsuario().getRun());
                psComp.setString(6, componente.getId());
                psComp.executeUpdate();

                if (componente instanceof Computador pc) {
                    psSubclase.setString(1, pc.getTipoComputador());
                    psSubclase.setInt(2, pc.getRam());

                } else if (componente instanceof Periferico pe) {
                    psSubclase.setString(1, pe.getTipoPeriferico());
                    psSubclase.setString(2, pe.getConexion());

                }
                psSubclase.setString(3, componente.getId());
                psSubclase.executeUpdate();

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar componente: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String id) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection();
        PreparedStatement ps = con.prepareStatement(DELETE)) {

            ps.setString(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar componente: " + e.getMessage(), e);
        }
    }

    public void eliminar(Componente componente) throws PersistenciaException {
        if (componente != null) {
            eliminar(componente.getId());
        }
    }
}
