package cl.duoc.evaluaciontransversalmaira.model;

public class Periferico extends Componente{

    public static final String TIPO = "Periferico";

    private boolean buenEstado;

    protected Periferico(String nombre, String marca, int cantidad, double duracionHoras, boolean disponible, boolean buenEstado) {
        super(nombre, marca, cantidad, duracionHoras, disponible);
        this.buenEstado = buenEstado;
    }

    public boolean isBuenEstado() {
        return buenEstado;
    }

    public void setBuenEstado(boolean buenEstado) {
        this.buenEstado = buenEstado;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }
}
