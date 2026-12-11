package cl.duoc.evaluaciontransversalmaira.dao;

import cl.duoc.evaluaciontransversalmaira.model.Usuario;

import java.util.List;

public interface UsuarioDAO {

    List<Usuario> obtenerTodos() throws PersistenciaException;

    void insertar(Usuario usuario) throws PersistenciaException;

    void actualizar(Usuario usuario) throws PersistenciaException;

    void eliminar(String run) throws PersistenciaException;
}
