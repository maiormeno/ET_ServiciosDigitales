package cl.duoc.evaluaciontransversalmaira.dao;

import cl.duoc.evaluaciontransversalmaira.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ComponenteMapper {

    public static Componente mapear(ResultSet rs) throws SQLException {
        String id = rs.getString("ID_COMPONENTE");
        String tipoComponente = rs.getString("TIPO_COMPONENTE");
        String nombre = rs.getString("NOM_COMPONENTE");
        String marca = rs.getString("MAR_COMPONENTE");
        int duracionHoras = rs.getInt("DUR_HOR_COMPONENTE");
        EstadoPrestamo estado = EstadoPrestamo.fromTexto(rs.getString("ESTADO_COMPONENTE"));
        Componente componente;

        //Entidad relacionada (usuario)
        Usuario usuario = new Usuario(
                rs.getString("RUN_USUARIO"),
                rs.getString("PNOMBRE_USUARIO"),
                rs.getString("PAPELLIDO_USUARIO"),
                rs.getString("COR_INST_USUARIO")
        );

        //Instanciar segun tipo componente
        if ("Computador".equalsIgnoreCase(tipoComponente)) {
            String tipoComputador = rs.getString("TIPO_COMPUTADOR");

            int ram = rs.getInt("RAM_COMPUTADOR");

            return new Computador(id, nombre, marca, duracionHoras, usuario, estado, tipoComputador, ram);

        } else {
            String tipoPeriferico = rs.getString("TIPO_PERIFERICO");

            String conexion = rs.getString("CON_PERIFERICO");

            return new Periferico(id, nombre, marca, duracionHoras, usuario, estado, tipoPeriferico, conexion);

        }
    }
}
