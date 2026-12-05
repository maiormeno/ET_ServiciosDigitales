package cl.duoc.evaluaciontransversalmaira.model;

public class Computador extends Componente implements Inventariable{

    public static final String TIPO = "Computador";

    private String codigo;
    private boolean presentaImagen;
    private boolean esInventariable;

    protected Computador(String nombre, String marca, int cantidad, double duracionHoras, boolean disponible, String codigo, boolean presentaImagen, boolean esInventariable) {
        super(nombre, marca, cantidad, duracionHoras, disponible);
        setCodigo(codigo);
        this.presentaImagen = presentaImagen;
        this.esInventariable = esInventariable;
    }

    public String getCodigo() {
        return codigo;
    }

    //el codigo no puede estar nulo ni vacío
    public void setCodigo(String codigo) {
        if(codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo.trim();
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
    public String getTipo() {
        return TIPO;
    }
}
