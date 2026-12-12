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
    private static final String SQL_TERRESTRE ="";
    private static final String SQL_ACUATICO="";
    private static final String SQL_SEMIACUATICO="";
    private static final String SQL_DELETE = "DELETE FROM dinosaurios WHERE id = ?";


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
                    String color_secundario=rs.getString("color secundario");
                    dinosaurio= new DinoTerrestre(id,especie,nombre,altura,color,estado,edad,patron,color_secundario);
                    ((DinoTerrestre)dinosaurio).setPatron(patron);
                }else if(id_tipo==2){
                    String dieta=rs.getString("dieta");
                    String forma_de_moverse=rs.getString("forma de moverse");
                    dinosaurio=new DinoAcuatico(id,especie,nombre,altura,color,estado,dieta,forma_de_moverse);
                }else{
                    String edad=rs.getString("edad");
                    boolean patron=rs.getBoolean("patron");
                    String color_secundario=rs.getString("color secundario");
                    String dieta=rs.getString("dieta");
                    dinosaurio=new DinoSemiacuatico(id,especie,nombre,altura,color,estado,edad,patron,color_secundario,dieta);
                    ((DinoSemiacuatico)dinosaurio).setPatron(patron);
                }
                dinosaurios.setId(id);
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

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1,dinosaurio.getId());
            ps.setString(2,dinosaurio.getEspecie());
            ps.setDouble(3,dinosaurio.getAltura());
            ps.setString(4, dinosaurio.getColor());
            ps.setString(5,dinosaurio.getEstadoDinosaurio());
            if (dinosaurio instanceof DinoTerrestre terrestre){
                ps.setString(6, terrestre.getEdad());
                ps.setBoolean(7, terrestre.isPatron());
                ps.setString(8, terrestre.getColorSecundario());
            } else if (dinosaurio instanceof DinoAcuatico acuatico) {
                ps.setString(9, acuatico.getDieta());
                ps.setString(10,acuatico.getFormaDeMoverse());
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
        String sql;

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql){
                 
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
    //Capacidad máxima por tipo Máximo 10 terrestres, 6 acuáticos y 6 semiacuáticos, sin contar los vendidos
    public void capacidadDinosaurios(){

    }
}
