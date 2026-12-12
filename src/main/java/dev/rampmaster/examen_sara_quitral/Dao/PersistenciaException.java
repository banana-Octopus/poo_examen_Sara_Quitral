package dev.rampmaster.examen_sara_quitral.Dao;

import java.sql.SQLException;

public class PersistenciaException extends RuntimeException {
    public final static String ALERTA_LECTURA = "error al leer el archivo";
    public final static String ALERTA_ESCRITURA = "error al escribir archivo";

    public PersistenciaException(String message) {
        super(message);
    }
    public PersistenciaException(String message, Throwable cause){
        super(message, cause);
    }

    public PersistenciaException(String errorAlEliminarLosDatos, SQLException e) {
        
    }
}
