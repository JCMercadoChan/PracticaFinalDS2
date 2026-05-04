package empleados.util;

public class ResultadoOperacion {
    private boolean error;
    private String mensaje;

    public ResultadoOperacion(boolean error, String mensaje) {
        this.error = error;
        this.mensaje = mensaje;
    }

    public boolean isError() {
        return error;
    }

    public String getMensaje() {
        return mensaje;
    }
}
