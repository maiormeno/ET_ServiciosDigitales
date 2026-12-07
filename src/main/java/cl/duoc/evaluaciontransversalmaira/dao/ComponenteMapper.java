package cl.duoc.evaluaciontransversalmaira.dao;

import cl.duoc.evaluaciontransversalmaira.model.Componente;
import cl.duoc.evaluaciontransversalmaira.model.Computador;
import cl.duoc.evaluaciontransversalmaira.model.Periferico;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ComponenteMapper {

    public static Componente mapear(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String marca = rs.getString("marca");
        double duracionHoras = rs.getDouble("duracion_horas");
        boolean dispoInmediata = rs.getBoolean("dispo_inmediata");
        Componente componente;
        int tipo = rs.getInt("id_tipo");

        if(tipo == 1) {
            //subtipo Computador
            String codigo = rs.getString("codigo");
            boolean presentaImagen = rs.getBoolean("presenta_imagen");
            boolean inventariable = rs.getBoolean("inventariable");

            componente = new Computador(nombre, marca, duracionHoras, dispoInmediata, codigo, presentaImagen, inventariable);

        } else {
            //subtipo Periferico
            boolean buenEstado = rs.getBoolean("buen_estado");

            componente = new Periferico(nombre, marca, duracionHoras, dispoInmediata, buenEstado);
        }

        componente.setId(id);

        return componente;
    }
}
