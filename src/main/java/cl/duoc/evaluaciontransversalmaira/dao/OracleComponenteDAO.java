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

    private static final String SELECT_ALL = "SELECT * FROM componente";
    private static final String INSERT_COMPUTADOR = "INSERT INTO componente (id_tipo, nombre, marca, duracion_horas, dispo_inmediata, codigo, presenta_imagen, inventariable) VALUES (1, ?, ?, ?, ?, ?, ?, ?)";
    private static final String INSERT_PERIFERICO = "INSERT INTO componente (id_tipo, nombre, marca, duracion_horas, dispo_inmediata, buen_estado) VALUES (2, ?, ?, ?, ?, ?)";
    private static final String UPDATE_COMPUTADOR = "UPDATE componente SET nombre = ?, marca = ?, duracion_horas = ?, dispo_inmediata = ?, codigo = ?, presenta_imagen = ?, inventariable = ? WHERE id = ?";
    private static final String UPDATE_PERIFERICO = "UPDATE componente SET nombre = ?, marca = ?, duracion_horas = ?, dispo_inmediata = ?, buen_estado = ? WHERE id = ?";
    private static final String DELETE = "DELETE FROM componente WHERE id = ?";

    public OracleComponenteDAO() {}

    @Override
    public List<Componente> obtenerTodos() throws PersistenciaException {
        ArrayList<Componente> componentes = new ArrayList<>();

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(SELECT_ALL);) {

            ResultSet rs = ps.executeQuery(); while (rs.next()) {
                componentes.add(ComponenteMapper.mapear(rs));
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener componente: " + e.getMessage());
        }

        return componentes;
    }

    @Override
    public void insertar(Componente componente) throws PersistenciaException {
        String sql = (componente instanceof Computador) ? INSERT_COMPUTADOR : INSERT_PERIFERICO;

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1,componente.getNombre());
            ps.setString(2,componente.getMarca());
            ps.setDouble(3,componente.getDuracionHoras());
            ps.setBoolean(4,componente.isDispoInmediata());

            if (componente instanceof Computador) {
                Computador computador = (Computador) componente;

                ps.setString(5,computador.getCodigo());
                ps.setBoolean(6,computador.isPresentaImagen());
                ps.setBoolean(7,computador.isEsInventariable());

            } else {
                Periferico periferico = (Periferico) componente;

                ps.setBoolean(5,periferico.isBuenEstado());
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar componente: " + e.getMessage());
        }

    }

    @Override
    public void actualizar(Componente componente) throws PersistenciaException {
        String sql = (componente instanceof Computador) ? UPDATE_COMPUTADOR : UPDATE_PERIFERICO;

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1,componente.getNombre());
            ps.setString(2,componente.getMarca());
            ps.setDouble(3,componente.getDuracionHoras());
            ps.setBoolean(4,componente.isDispoInmediata());

            if (componente instanceof Computador) {
                Computador computador = (Computador) componente;

                ps.setString(5,computador.getCodigo());
                ps.setBoolean(6,computador.isPresentaImagen());
                ps.setBoolean(7,computador.isEsInventariable());

            } else {
                Periferico periferico = (Periferico) componente;

                ps.setBoolean(5,periferico.isBuenEstado());
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar componente: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(DELETE)) {

            ps.setInt(1, id);

            ps.execute();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar componente: " + e.getMessage());
        }
    }

    public void eliminar(Componente componente) throws PersistenciaException {

        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(DELETE)) {

            ps.setInt(1, componente.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar componente: " + e.getMessage());
        }
    }
}
