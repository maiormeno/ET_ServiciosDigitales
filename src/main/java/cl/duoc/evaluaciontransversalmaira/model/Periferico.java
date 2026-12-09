package cl.duoc.evaluaciontransversalmaira.model;

public class Periferico extends Componente {

    public static final String TIPO = "Periferico";

    private String tipoPeriferico; //mouse, teclado, audifonos
    private String conexion; //USB, inalambrico

    public Periferico(String id, String nombre, String marca, int duracionHoras, Usuario usuario, EstadoPrestamo estado, String tipoPeriferico, String conexion) {
        super(id, nombre, marca, duracionHoras, usuario, estado);
        setTipoPeriferico(tipoPeriferico);
        setConexion(conexion);
    }

    //G y S
    public String getTipoPeriferico() {
        return tipoPeriferico;
    }

    //Validacion tipo periferico
    public void setTipoPeriferico(String tipoPeriferico) {
        //Verificar que solo se marquen los tipos correspondientes
        if (tipoPeriferico == null || (!tipoPeriferico.equalsIgnoreCase("Mouse")
                && !tipoPeriferico.equalsIgnoreCase("Teclado")
                && !tipoPeriferico.equalsIgnoreCase("Audifonos") && !tipoPeriferico.equalsIgnoreCase("Audífonos"))) {

            throw new ValidacionException("tipoPeriferico", "El tipo de Periférico debe ser Mouse, Teclado o Audífonos.");
        }

        if (tipoPeriferico.equalsIgnoreCase("Mouse")) {
            this.tipoPeriferico = "Mouse";

        } else if (tipoPeriferico.equalsIgnoreCase("Teclado")) {
            this.tipoPeriferico = "Teclado";

        } else {
            this.tipoPeriferico = "Audífonos";
        }
    }

    public String getConexion() {
        return conexion;
    }

    //Validacion tipo de conexion al periferico
    public void setConexion(String conexion) {
        //Verificar que solo sea USB o Inalámbrico
        if (conexion == null || (!conexion.equalsIgnoreCase("USB")
                && !conexion.equalsIgnoreCase("Inalambrico") && !conexion.equalsIgnoreCase("Inalámbrico"))) {

            throw new ValidacionException("conexion", "La conexion debe ser USB o Inalámbrico");
        }

        if (conexion.equalsIgnoreCase("USB")) {
            this.conexion = "USB";

        } else {
            this.conexion = "Inalámbrico";
        }
    }

    //Métodos de comportamiento en Periféricos
    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public int calcularPuntajePrioridad() {
        int puntajeBase = 5 + getDuracionHoras();

        if ("Inalámbrico".equalsIgnoreCase(conexion)) {
            return puntajeBase + 5;
        }
        return puntajeBase;
    }
}
