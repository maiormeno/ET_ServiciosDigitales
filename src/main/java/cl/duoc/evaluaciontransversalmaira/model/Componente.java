package cl.duoc.evaluaciontransversalmaira.model;

public abstract class Componente {

    public static final int DURACION_MIN = 1;
    public static final int DURACION_MAX = 48;

    private String id;
    private String nombre;
    private String marca;
    private int duracionHoras;
    private Usuario usuario;
    private EstadoPrestamo estado;

    protected Componente(String id, String nombre, String marca, int duracionHoras, Usuario usuario, EstadoPrestamo estado) {
        setId(id);
        setNombre(nombre);
        setMarca(marca);
        setDuracionHoras(duracionHoras);
        setUsuario(usuario);
        this.estado = (estado != null) ? estado : EstadoPrestamo.SOLICITADO;
    }

    public String getId() {
        return id;
    }

    //Validaciones id - formato
    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new ValidacionException("id", "Identificador obligatorio.");
        }

        String idLimpio = id.trim().toUpperCase();

        if (!idLimpio.matches("SD-[CP]")) {
            throw new ValidacionException("id","Formato incorrecto del identificador.");
        }
        this.id = idLimpio;
    }

    public String getNombre() {
        return nombre;
    }

    //Nombre no puede ser nulo ni vacío
    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()) {
            throw new ValidacionException("nombre", "Nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getMarca() {
        return marca;
    }

    //Marca no puede ser nulo ni vacío
    public void setMarca(String marca) {
        if(marca == null || marca.isBlank()) {
            throw new ValidacionException("marca", "Marca no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    //La duracionHoras del préstamo solo entre 1 a 48 horas
    public void setDuracionHoras(int duracionHoras) {
        if(duracionHoras < DURACION_MIN || duracionHoras > DURACION_MAX) {
            throw new ValidacionException("duracion", "La duracion en horas del préstamo es entre 1 y 48");

        }
        this.duracionHoras = duracionHoras;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    //Validacion usuario - asignar
    public void setUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new ValidacionException("usuario", "Debe asignar un usuario al prestamo.");
        }
        this.usuario = usuario;
    }

    public EstadoPrestamo getEstado() {
        return estado;
    }

    //Validaciones estado - excepciones
    public void setEstado(EstadoPrestamo estado) {
        if (estado == null) {
            throw new ValidacionException("estado", "Estado no puede ser nulo.");
        }
        this.estado = estado;
    }


    //Metodos de comportamiento

    //Avance estado
    public void avanzarEstado() {
        this.estado = this.estado.siguiente();
    }

    public boolean esEditableEliminable() {
        return this.estado != EstadoPrestamo.REVISADO;
    }

    //Calcular puntaje prioridad
    public abstract int calcularPuntajePrioridad();

    public abstract String getTipo();

}
