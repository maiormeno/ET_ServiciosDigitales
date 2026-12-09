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

    public int getRam() {
        return ram;
    }

    //Validacion de memoria Ram
    public void setRam(int ram) {
        if (ram < RAM_MIN || ram > RAM_MAX) {
            throw new ValidacionException("ram","La memoria RAM debe estar entre 4 GB y 64 GB.");
        }
        this.ram = ram;
    }


    //Metodos de comportamiento
    @Override
    public int calcularPuntajePrioridad() {
        int puntajeBase = 10 + (2 * getDuracionHoras());

        //Si Computador es de Escritorio
        if ("Escritorio".equalsIgnoreCase(tipoComputador)) {
            return puntajeBase;
        }

        //Si Computador es Notebook
        if("Notebook".equalsIgnoreCase(tipoComputador)) {
            return puntajeBase + 15;
        }
        return 0;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    //Metodos interfaz
    @Override
    public String obtenerCodigoInventario() {
        return getId();
    }

    @Override
    public boolean requiereRevisionTecnica() {
        //Requiere revision tecnica cuando el estado del computador ser DEVUELTO
        return getEstado() == EstadoPrestamo.DEVUELTO;
    }
}
