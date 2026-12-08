package cl.duoc.evaluaciontransversalmaira.model;

import java.util.Objects;

//Entidad relacionada
public class Usuario {

    public static final int LARGO_MAX_RUN = 13;
    public static final int LARGO_MAX_NOMBRE = 50;
    public static final int LARGO_MAX_APELLIDO = 100;

    private String run;
    private String pnombre;
    private String papellido;
    private String correoInst;

    //Constructor
    public Usuario(String run, String pnombre, String papellido, String correoInst) {
        setRun(run);
        setPnombre(pnombre);
        setPapellido(papellido);
        setCorreoInst(correoInst);
    }

    // G y S
    public String getRun() {
        return run;
    }

    public void setRun(String run) {

        if (run == null || run.isBlank()) {
            throw new ValidacionException("usuario", "El RUN del usuario es obligatorio.");
        }

        String runLimpio = run.trim().toUpperCase();

        if (runLimpio.length() > LARGO_MAX_RUN) {
            throw new ValidacionException("usuario", "El RUN admite hasta 13 caracteres.");
        }
        this.run = run;
    }

    public String getPnombre() {
        return pnombre;
    }

    public void setPnombre(String pnombre) {

        if (pnombre == null || pnombre.isBlank()) {
            throw new ValidacionException("usuario", "El primer nombre es obligatorio.");
        }

        if (pnombre.trim().length() > LARGO_MAX_NOMBRE) {
            throw new ValidacionException("usuario", "El nombre admite hasta 50 caracteres.");
        }
        this.pnombre = pnombre;
    }

    public String getPapellido() {
        return papellido;
    }

    public void setPapellido(String papellido) {

        if (papellido == null || papellido.isBlank()) {
            throw new ValidacionException("usuario", "El primer apellido es obligatorio.");
        }

        if (papellido.trim().length() > LARGO_MAX_APELLIDO) {
            throw new ValidacionException("usuario", "El apellido admite hasta 100 caracteres.");
        }
        this.papellido = papellido;
    }

    public String getCorreoInst() {
        return correoInst;
    }

    public void setCorreoInst(String correoInst) {

        if (correoInst == null || correoInst.isBlank()) {
            throw new ValidacionException("usuario", "El correo institucional es obligatorio.");
        }
        String correoLimpio = correoInst.trim().toLowerCase();

        if (!correoInst.contains("@")) {
            throw new ValidacionException("usuario", "El formato del correo institucional es incorrecto.");
        }
        this.correoInst = correoInst;
    }

    //Metodos de comportamiento
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Usuario usuario)) {
            return false;
        }
        return Objects.equals(run, usuario.run);
    }

    @Override
    public int hashCode() {
        return Objects.hash(run);
    }

    @Override
    public String toString() {
        return pnombre + " " + papellido + " " + run;
    }

}
