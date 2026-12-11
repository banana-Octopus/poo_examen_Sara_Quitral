package dev.rampmaster.examen_sara_quitral.Dao;

import dev.rampmaster.examen_sara_quitral.model.Dinosaurio;

import java.util.List;

public class MyDinosaurioDAO implements DinosauriosDAO{


    @Override
    public List<Dinosaurio> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(Dinosaurio dinosaurio) throws PersistenciaException {

    }

    @Override
    public void actualizar(Dinosaurio dinosaurio) throws PersistenciaException {

    }

    @Override
    public void limpiar(Dinosaurio dinosaurio) throws PersistenciaException {

    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

    }
}
