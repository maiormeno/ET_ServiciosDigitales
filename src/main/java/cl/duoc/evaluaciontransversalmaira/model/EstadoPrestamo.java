package cl.duoc.evaluaciontransversalmaira.model;

public enum EstadoPrestamo {
    SOLICITADO("Solicitado"),
    DEVUELTO("Devuelto"),
    REVISADO("Revisado");

    private final String etiqueta;

    EstadoPrestamo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public EstadoPrestamo siguiente() {

        return switch (this) {
            case SOLICITADO -> DEVUELTO;
            case DEVUELTO -> REVISADO;
            case REVISADO -> throw new ValidacionException("estado", "El componente ya fue revisado.");
        };
    }

    public static EstadoPrestamo fromTexto(String texto) {

        for (EstadoPrestamo e : values()) {

            if (e.name().equalsIgnoreCase(texto) || e.etiqueta.equalsIgnoreCase(texto)) {
                return e;
            }
        }

        throw new ValidacionException("estado", "Estado inválido: " + texto);
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
