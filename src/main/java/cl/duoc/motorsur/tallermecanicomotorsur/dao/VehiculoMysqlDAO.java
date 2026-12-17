package cl.duoc.motorsur.tallermecanicomotorsur.dao;

import cl.duoc.motorsur.tallermecanicomotorsur.conexion.ConexionBD;
import cl.duoc.motorsur.tallermecanicomotorsur.model.Auto;
import cl.duoc.motorsur.tallermecanicomotorsur.model.Camion;
import cl.duoc.motorsur.tallermecanicomotorsur.model.Motocicleta;
import cl.duoc.motorsur.tallermecanicomotorsur.model.Vehiculo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoMysqlDAO implements VehiculoDAO{

    private static final int AUTO = 1;
    private static final int MOTOCICLETA = 2;
    private static final int CAMION = 3;

    @Override
    public List<Vehiculo> listarTodos() throws PersistenciaException {
        String sql = """
                SELECT patente, id_tipo, id_estado, rut, marca, modelo,
                       anio_fabricacion, kilometraje, cantidad_puertas, combustible,
                       cilindrada, tipo_uso, capacidad_carga, cantidad_ejes
                FROM vehiculo
                ORDER BY patente
                """;

        List<Vehiculo> vehiculos = new ArrayList<>();

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet filas = sentencia.executeQuery()) {

            while (filas.next()) {
                vehiculos.add(leerVehiculo(filas));
            }
        } catch (SQLException | IllegalArgumentException e) {
            throw error("cargar los vehículos", e);
        }

        return vehiculos;
    }

    @Override
    public Vehiculo buscarPorPatente(String patente) throws PersistenciaException {
        if (patente == null || patente.trim().isEmpty()) {
            throw new IllegalArgumentException("La patente no puede estar vacía.");
        }

        String sql = """
                SELECT patente, id_tipo, id_estado, rut, marca, modelo,
                       anio_fabricacion, kilometraje, cantidad_puertas, combustible,
                       cilindrada, tipo_uso, capacidad_carga, cantidad_ejes
                FROM vehiculo
                WHERE patente = ?
                """;

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, patente.trim().toUpperCase());

            try (ResultSet filas = sentencia.executeQuery()) {
                if (filas.next()) {
                    return leerVehiculo(filas);
                }
                return null;
            }
        } catch (SQLException | IllegalArgumentException e) {
            throw error("buscar el vehículo por patente", e);
        }
    }

    @Override
    public void insertar(Vehiculo vehiculo) throws PersistenciaException {
        String sql = """
                INSERT INTO vehiculo (
                    patente, id_tipo, id_estado, rut, marca, modelo,
                    anio_fabricacion, kilometraje, cantidad_puertas, combustible,
                    cilindrada, tipo_uso, capacidad_carga, cantidad_ejes
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            asignarDatos(sentencia, vehiculo);

            if (sentencia.executeUpdate() == 0) {
                throw new PersistenciaException("No se ha podido insertar el vehículo.");
            }
        } catch (SQLException | IllegalArgumentException e) {
            throw error("insertar el vehículo", e);
        }
    }

    @Override
    public void actualizar(Vehiculo vehiculo) throws PersistenciaException {
        String sql = """
                UPDATE vehiculo
                SET id_tipo = ?, id_estado = ?, rut = ?, marca = ?, modelo = ?,
                    anio_fabricacion = ?, kilometraje = ?, cantidad_puertas = ?, combustible = ?,
                    cilindrada = ?, tipo_uso = ?, capacidad_carga = ?, cantidad_ejes = ?
                WHERE patente = ?
                """;

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            asignarDatosActualizacion(sentencia, vehiculo);

            if (sentencia.executeUpdate() == 0) {
                throw new PersistenciaException("No se ha encontrado el vehículo.");
            }
        } catch (SQLException | IllegalArgumentException e) {
            throw error("actualizar el vehículo", e);
        }
    }

    @Override
    public void eliminar(String patente) throws PersistenciaException {
        if (patente == null || patente.trim().isEmpty()) {
            throw new IllegalArgumentException("La patente no puede estar vacía.");
        }

        String sql = "DELETE FROM vehiculo WHERE patente = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, patente.trim().toUpperCase());

            if (sentencia.executeUpdate() == 0) {
                throw new PersistenciaException("No se ha encontrado el vehículo.");
            }
        } catch (SQLException | IllegalArgumentException e) {
            throw error("eliminar el vehículo", e);
        }
    }

    private PersistenciaException error(String operacion, Exception causa) {
        String ayuda = "Ayuda en los datos y configuración de MySQL.";
        if (causa instanceof SQLException sql && sql.getSQLState() != null) {
            ayuda = "No hay conexión con MySQL o hay un error en los datos.";
        }
        return new PersistenciaException("No se pudo " + operacion + ". " + ayuda, causa);
    }

    private Vehiculo leerVehiculo(ResultSet fila) throws SQLException {
        String patente = fila.getString("patente");
        int idTipo = fila.getInt("id_tipo");
        int idEstado = fila.getInt("id_estado");
        String rut = fila.getString("rut");
        String marca = fila.getString("marca");
        String modelo = fila.getString("modelo");
        int anioFabricacion = fila.getInt("anio_fabricacion");
        int kilometraje = fila.getInt("kilometraje");

        return switch (idTipo) {
            case AUTO -> new Auto(
                    patente, idTipo, idEstado, rut, marca, modelo,
                    anioFabricacion, kilometraje,
                    fila.getInt("cantidad_puertas"),
                    fila.getString("combustible")
            );
            case MOTOCICLETA -> new Motocicleta(
                    patente, idTipo, idEstado, rut, marca, modelo,
                    anioFabricacion, kilometraje,
                    fila.getInt("cilindrada"),
                    fila.getString("tipo_uso")
            );
            case CAMION -> new Camion(
                    patente, idTipo, idEstado, rut, marca, modelo,
                    anioFabricacion, kilometraje,
                    fila.getDouble("capacidad_carga"),
                    fila.getInt("cantidad_ejes")
            );
            default -> throw new SQLException("Tipo de vehículo fuera del catálogo esperado.");
        };
    }

    private void asignarDatos(PreparedStatement sentencia, Vehiculo vehiculo) throws SQLException {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo.");
        }

        sentencia.setString(1, vehiculo.getPatente());
        sentencia.setInt(3, vehiculo.getIdEstado());
        sentencia.setString(4, vehiculo.getRut());
        sentencia.setString(5, vehiculo.getMarca());
        sentencia.setString(6, vehiculo.getModelo());
        sentencia.setInt(7, vehiculo.getAnioFabricacion());
        sentencia.setInt(8, vehiculo.getKilometraje());

        if (vehiculo instanceof Auto auto) {
            sentencia.setInt(2, AUTO);
            sentencia.setInt(9, auto.getCantidadPuertas());
            sentencia.setString(10, auto.getCombustible());
            sentencia.setNull(11, Types.INTEGER);
            sentencia.setNull(12, Types.VARCHAR);
            sentencia.setNull(13, Types.DECIMAL);
            sentencia.setNull(14, Types.INTEGER);
        } else if (vehiculo instanceof Motocicleta moto) {
            sentencia.setInt(2, MOTOCICLETA);
            sentencia.setNull(9, Types.INTEGER);
            sentencia.setNull(10, Types.VARCHAR);
            sentencia.setInt(11, moto.getCilindrada());
            sentencia.setString(12, moto.getTipoUso());
            sentencia.setNull(13, Types.DECIMAL);
            sentencia.setNull(14, Types.INTEGER);
        } else if (vehiculo instanceof Camion camion) {
            sentencia.setInt(2, CAMION);
            sentencia.setNull(9, Types.INTEGER);
            sentencia.setNull(10, Types.VARCHAR);
            sentencia.setNull(11, Types.INTEGER);
            sentencia.setNull(12, Types.VARCHAR);
            sentencia.setDouble(13, camion.getCapacidadCarga());
            sentencia.setInt(14, camion.getCantidadEjes());
        } else {
            throw new SQLException("Tipo de vehículo fuera del catálogo esperado.");
        }
    }

    private void asignarDatosActualizacion(PreparedStatement sentencia, Vehiculo vehiculo) throws SQLException {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo.");
        }

        sentencia.setInt(2, vehiculo.getIdEstado());
        sentencia.setString(3, vehiculo.getRut());
        sentencia.setString(4, vehiculo.getMarca());
        sentencia.setString(5, vehiculo.getModelo());
        sentencia.setInt(6, vehiculo.getAnioFabricacion());
        sentencia.setInt(7, vehiculo.getKilometraje());
        sentencia.setString(14, vehiculo.getPatente());

        if (vehiculo instanceof Auto auto) {
            sentencia.setInt(1, AUTO);
            sentencia.setInt(8, auto.getCantidadPuertas());
            sentencia.setString(9, auto.getCombustible());
            sentencia.setNull(10, Types.INTEGER);
            sentencia.setNull(11, Types.VARCHAR);
            sentencia.setNull(12, Types.DECIMAL);
            sentencia.setNull(13, Types.INTEGER);
        } else if (vehiculo instanceof Motocicleta moto) {
            sentencia.setInt(1, MOTOCICLETA);
            sentencia.setNull(8, Types.INTEGER);
            sentencia.setNull(9, Types.VARCHAR);
            sentencia.setInt(10, moto.getCilindrada());
            sentencia.setString(11, moto.getTipoUso());
            sentencia.setNull(12, Types.DECIMAL);
            sentencia.setNull(13, Types.INTEGER);
        } else if (vehiculo instanceof Camion camion) {
            sentencia.setInt(1, CAMION);
            sentencia.setNull(8, Types.INTEGER);
            sentencia.setNull(9, Types.VARCHAR);
            sentencia.setNull(10, Types.INTEGER);
            sentencia.setNull(11, Types.VARCHAR);
            sentencia.setDouble(12, camion.getCapacidadCarga());
            sentencia.setInt(13, camion.getCantidadEjes());
        } else {
            throw new SQLException("Tipo de vehículo fuera del catálogo esperado.");
        }
    }

}
