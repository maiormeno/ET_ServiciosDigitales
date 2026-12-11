package cl.duoc.evaluaciontransversalmaira.dao;

import cl.duoc.evaluaciontransversalmaira.model.Componente;

import java.util.List;

public interface ComponenteDAO {

    List<Componente> obtenerTodos() throws PersistenciaException;

    void insertar(Componente componente) throws PersistenciaException;

    void actualizar(Componente componente) throws PersistenciaException;

    void eliminar(String id) throws PersistenciaException;
}
