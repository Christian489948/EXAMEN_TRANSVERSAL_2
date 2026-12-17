package cl.duoc.motorsur.tallermecanicomotorsur.dao;

import cl.duoc.motorsur.tallermecanicomotorsur.model.Vehiculo;
import java.util.List;

public interface VehiculoDAO {

    void insertar(Vehiculo vehiculo) throws PersistenciaException;

    void actualizar(Vehiculo vehiculo) throws PersistenciaException;

    void eliminar(String patente) throws PersistenciaException;

    Vehiculo buscarPorPatente(String patente) throws PersistenciaException;

    List<Vehiculo> listarTodos() throws PersistenciaException;

}
