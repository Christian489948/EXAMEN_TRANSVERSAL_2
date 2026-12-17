package cl.duoc.motorsur.tallermecanicomotorsur.model;

public class Camion extends Vehiculo{

    public static final String TIPO = "Camion";
    private static final double COSTO_BASE = 80000.0;
    private static final double COSTO_POR_EJE = 15000.0;

    private double capacidadCarga;
    private int cantidadEjes;

    public Camion(String patente, int idTipo, int idEstado, String rut,
                  String marca, String modelo, int anioFabricacion, int kilometraje,
                  double capacidadCarga, int cantidadEjes) {
        super(patente, idTipo, idEstado, rut, marca, modelo, anioFabricacion, kilometraje);
        setCapacidadCarga(capacidadCarga);
        setCantidadEjes(cantidadEjes);
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        if (capacidadCarga <= 0 || capacidadCarga > 45.0) {
            throw new IllegalArgumentException("La capacidad de carga debe ser mayor a 0 y como maximo alcanzar 45 toneladas.");
        }
        this.capacidadCarga = capacidadCarga;
    }

    public int getCantidadEjes() {
        return cantidadEjes;
    }

    public void setCantidadEjes(int cantidadEjes) {
        if (cantidadEjes < 2 || cantidadEjes > 9) {
            throw new IllegalArgumentException("La cantidad de ejes debe estar entre 2 y 9.");
        }
        this.cantidadEjes = cantidadEjes;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoServicio() {
        return COSTO_BASE + (cantidadEjes * COSTO_POR_EJE);
    }

}
