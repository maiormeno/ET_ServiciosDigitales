package cl.duoc.evaluaciontransversalmaira.dao;

import cl.duoc.evaluaciontransversalmaira.model.Usuario;

import java.util.List;

public class OracleUsuarioDAO implements UsuarioDAO{

    private static final String SELECT_ALL = "SELECT * FROM USUARIO";



    @Override
    public List<Usuario> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(Usuario usuario) throws PersistenciaException {

    }

    @Override
    public void eliminar(String run) throws PersistenciaException {

    }
}
