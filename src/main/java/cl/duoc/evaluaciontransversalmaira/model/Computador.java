package cl.duoc.evaluaciontransversalmaira.model;

public class Computador extends Componente implements Inventariable{

    public static final String TIPO = "Computador";
    public static final int RAM_MIN = 4;
    public static final int RAM_MAX = 64;

    private String tipoComputador;
    private int ram;
    private boolean presentaImagen;

    public Computador(String id, String nombre, String marca, int duracionHoras, Usuario usuario, EstadoPrestamo estado, String tipoComputador, int ram, boolean presentaImagen) {
        super(id, nombre, marca, duracionHoras, usuario, estado);
        setTipoComputador(tipoComputador);
        setRam(ram);
        this.presentaImagen = presentaImagen;
    }

   public String getTipoComputador() {
        return tipoComputador;
   }

   //Validacion tipo computador (notebook o escritorio)
    public void setTipoComputador(String tipoComputador) {
        if (tipoComputador == null || (!tipoComputador.equalsIgnoreCase("Escritorio") && !tipoComputador.equalsIgnoreCase("Notebook"))) {
            throw new ValidacionException("tipoComputador", "El tipo debe ser Notebook o Escritorio.");

        }
        this.tipoComputador = tipoComputador.equalsIgnoreCase("Notebook") ? "Notebook" : "Escritorio";
    }

    public boolean isPresentaImagen() {
        return presentaImagen;
    }

    public void setPresentaImagen(boolean presentaImagen) {
        this.presentaImagen = presentaImagen;
    }

    @Override
    public boolean isEsInventariable() {
        return esInventariable;
    }

    @Override
    public void setEsInventariable(boolean esInventariable) {
        this.esInventariable = esInventariable;
    }

    @Override
    public int calcularPuntajePrioridad() {
        return 0;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }
}
