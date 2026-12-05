package cl.duoc.evaluaciontransversalmaira.model;

public class Componente {

    public static final int DURACION_MIN = 1;
    public static final int DURACION_MAX = 48;

    private String nombre;
    private String marca;
    private int cantidad;
    private double duracionHoras;
    private boolean disponible;

    protected Componente(String nombre, String marca, int cantidad, double duracionHoras, boolean disponible) {
        setNombre(nombre);
        setMarca(marca);
        setCantidad(cantidad);
        setDuracionHoras(duracionHoras);
        this.disponible = disponible;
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

    public int getCantidad() {
        return cantidad;
    }

    //cantidad solo puede ser 1
    public void setCantidad(int cantidad) {
        if(cantidad != 1) {
            throw new IllegalArgumentException("Solo se puede un componente");
        }
        this.cantidad = cantidad;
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

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    //Metodos de comportamiento
    public String getTipo() {
        return null;
    }

}
