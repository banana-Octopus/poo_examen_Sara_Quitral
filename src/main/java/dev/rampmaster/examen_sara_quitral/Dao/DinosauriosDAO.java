package dev.rampmaster.examen_sara_quitral.Dao;

import dev.rampmaster.examen_sara_quitral.model.Dinosaurio;

import java.util.List;

public interface DinosauriosDAO {
    List<Dinosaurio> obtenerTodos() throws PersistenciaException;

    void insertar(Dinosaurio dinosaurio) throws PersistenciaException;
    void actualizar(Dinosaurio dinosaurio) throws PersistenciaException;
    void limpiar(Dinosaurio dinosaurio) throws PersistenciaException;
    void eliminar(int id) throws PersistenciaException;

}
