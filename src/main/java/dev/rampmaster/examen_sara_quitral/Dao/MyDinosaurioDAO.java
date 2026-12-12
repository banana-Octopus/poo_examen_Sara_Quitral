package dev.rampmaster.examen_sara_quitral.Dao;

import dev.rampmaster.examen_sara_quitral.conecciones.ConexionBD;
import dev.rampmaster.examen_sara_quitral.model.DinoAcuatico;
import dev.rampmaster.examen_sara_quitral.model.DinoSemiacuatico;
import dev.rampmaster.examen_sara_quitral.model.DinoTerrestre;
import dev.rampmaster.examen_sara_quitral.model.Dinosaurio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MyDinosaurioDAO implements DinosauriosDAO{
    private static final String SQL_SELECT_ALL = "SELECT * FROM dinosaurios";
    private static final String SQL_TERRESTRE ="INSERT INTO dinosaurios(id, especie, nombre, altura, color, estado,ead, patron,color_secundario,dieta, formaDeMoverse)"+
            "VALUES (?,?,?,?,?,?,?,?,?,?,?)";
    private static final String SQL_ACUATICO="INSERT INTO dinosaurios(id, especie, nombre, altura, color, estado,ead, patron,color_secundario,dieta, formaDeMoverse)" +
            "VALUES (?,?,?,?,?,?,?,?,?,?,?)";
    private static final String SQL_SEMIACUATICO="INSERT INTO dinosaurios(id, especie, nombre, altura, color, estado,ead, patron,color_secundario,dieta, formaDeMoverse)" +
            "VALUES (?,?,?,?,?,?,?,?,?,?,?)";
    private static final String SQL_DELETE = "DELETE FROM dinosaurios WHERE id = ?";
    private static final String SQL_UPDATE="UPDATE dinosaurios SET nombre=?, alura=?, edad=?, estado=? WHERE id=?";


    @Override
    public List<Dinosaurio> obtenerTodos() throws PersistenciaException {
        ArrayList<Dinosaurio> dinosaurios =new ArrayList<>();
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_SELECT_ALL);
        ){
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Dinosaurio dinosaurio;
                int id=rs.getInt("id");
                int id_tipo=rs.getInt("tipo");
                String especie=rs.getString("especie");
                String nombre=rs.getString("nombre");
                double altura=rs.getDouble("altura");
                String color=rs.getString("color");
                String estado=rs.getString("estado");
                if(id_tipo==1){
                    String edad=rs.getString("edad");
                    boolean patron=rs.getBoolean("patron");
                    String color_secundario=rs.getString("color_secundario");
                    dinosaurio= new DinoTerrestre(especie,nombre,altura,color,estado,edad,patron,color_secundario);
                    ((DinoTerrestre)dinosaurio).setPatron(patron);
                }else if(id_tipo==2){
                    String dieta=rs.getString("dieta");
                    String forma_de_moverse=rs.getString("forma_de_moverse");
                    dinosaurio=new DinoAcuatico(especie,nombre,altura,color,estado,dieta,forma_de_moverse);
                }else{
                    String edad=rs.getString("edad");
                    boolean patron=rs.getBoolean("patron");
                    String color_secundario=rs.getString("color secundario");
                    String dieta=rs.getString("dieta");
                    dinosaurio= new DinoSemiacuatico(especie,nombre,altura,color,estado,edad,patron,color_secundario,dieta);
                    ((DinoSemiacuatico)dinosaurio).setPatron(patron);
                }
                dinosaurio.setId(id);
                dinosaurios.add(dinosaurio);
            }

        } catch (SQLException e) {
            throw new PersistenciaException("error al buscar dinosaurios", e);
        }
        return dinosaurios;
    }

    @Override
    public void insertar(Dinosaurio dinosaurio) throws PersistenciaException {
        String sql;
        if (dinosaurio instanceof DinoTerrestre) {
            sql= SQL_TERRESTRE;
        } else if (dinosaurio instanceof  DinoAcuatico) {
            sql=SQL_ACUATICO;
        }else {
            sql=SQL_SEMIACUATICO;
        }
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1,dinosaurio.getId());
            ps.setString(2,dinosaurio.getEspecie());
            ps.setString(3,dinosaurio.getNombre());
            ps.setDouble(4,dinosaurio.getAltura());
            ps.setString(5, dinosaurio.getColor());
            ps.setString(6,dinosaurio.getEstadoDinosaurio());
            if (dinosaurio instanceof DinoTerrestre terrestre){
                ps.setString(7, terrestre.getEdad());
                ps.setBoolean(8, terrestre.isPatron());
                ps.setString(9, terrestre.getColorSecundario());
            } else if (dinosaurio instanceof DinoAcuatico acuatico) {
                ps.setString(10, acuatico.getDieta());
                ps.setString(11,acuatico.getFormaDeMoverse());
            } else if (dinosaurio instanceof  DinoSemiacuatico semiAcuatico) {
                ps.setString(7, semiAcuatico.getEdad());
                ps.setBoolean(8, semiAcuatico.isPatron());
                ps.setString(9, semiAcuatico.getColorSecundario());
                ps.setString(10, semiAcuatico.getDieta());
            }
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    dinosaurio.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
        @Override
    public void actualizar(Dinosaurio dinosaurio) throws PersistenciaException {
            try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_UPDATE)){
//                nombre, edad, altura, demostrando el paso del tiempo de los dinosaurios que no han sido comprados.
                ps.setString(3,dinosaurio.getNombre());
                ps.setDouble(4,dinosaurio.getAltura());
                ps.setString(6,dinosaurio.getEstadoDinosaurio());
                if (dinosaurio instanceof DinoTerrestre terrestre){
                    ps.setString(7, terrestre.getEdad());
                } else if (dinosaurio instanceof  DinoSemiacuatico semiAcuatico) {
                    ps.setString(7, semiAcuatico.getEdad());
                }
                ps.executeUpdate();

            } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }

    @Override
    public void limpiar(Dinosaurio dinosaurio) throws PersistenciaException {

    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_DELETE);){
            ps.setInt(1, id);
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException("error al eliminar los datos", e);
        }

    }
}
