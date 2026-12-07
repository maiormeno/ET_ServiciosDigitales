package cl.duoc.evaluaciontransversalmaira.model;

public class Componente {

    public static final int DURACION_MIN = 1;
    public static final int DURACION_MAX = 48;

    private int id;
    private String nombre;
    private String marca;
    private double duracionHoras;
    private boolean dispoInmediata;

    protected Componente(String nombre, String marca, double duracionHoras, boolean dispoInmediata) {
        setNombre(nombre);
        setMarca(marca);
        setDuracionHoras(duracionHoras);
        this.dispoInmediata = dispoInmediata;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id no puede ser negativo.");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    //nombre no puede ser nulo ni vacío
    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getMarca() {
        return marca;
    }

    //marca no puede ser nulo ni vacío
    public void setMarca(String marca) {
        if(marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("Marca no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    //la duracionHoras del préstamo solo entre 1 a 48 horas
    public void setDuracionHoras(double duracionHoras) {
        if(duracionHoras < DURACION_MIN || duracionHoras > DURACION_MAX) {
            throw new IllegalArgumentException("La duracion en horas del préstamo es entre 1 y 48");

        }
        this.duracionHoras = duracionHoras;
    }

    public boolean isDispoInmediata() {
        return dispoInmediata;
    }

    public void setDispoInmediata(boolean dispoInmediata) {
        this.dispoInmediata = dispoInmediata;
    }

    //Metodos de comportamiento
    public String getTipo() {
        return null;
    }

}
