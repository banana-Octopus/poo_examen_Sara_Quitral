package dev.rampmaster.examen_sara_quitral.Dao;

public class PersistenciaException extends RuntimeException {
    public final static String ALERTA_LECTURA = "error al leer el archivo";
    public final static String ALERTA_ESCRITURA = "error al escribir archivo";

    public PersistenciaException(String message) {
        super(message);
    }
}
