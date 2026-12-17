package cl.duoc.motorsur.tallermecanicomotorsur.model;

public class Motocicleta extends Vehiculo{

    public static final String TIPO = "Motocicleta";
    private static final double COSTO_BASE = 28000.0;
    private static final double RECARGO_CILINDRADA = 7000.0;

    private int cilindrada;
    private String tipoUso;

    public Motocicleta(String patente, int idTipo, int idEstado, String rut,
                       String marca, String modelo, int anioFabricacion, int kilometraje,
                       int cilindrada, String tipoUso) {
        super(patente, idTipo, idEstado, rut, marca, modelo, anioFabricacion, kilometraje);
        setCilindrada(cilindrada);
        setTipoUso(tipoUso);
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        if (cilindrada < 50 || cilindrada > 2000) {
            throw new IllegalArgumentException("La cilindrada debe estar entre 50 y 2000 cc.");
        }
        this.cilindrada = cilindrada;
    }

    public String getTipoUso() {
        return tipoUso;
    }

    public void setTipoUso(String tipoUso) {
        if (tipoUso == null || tipoUso.isEmpty()) {
            throw new IllegalArgumentException("El tipo de uso no puede estar vacio");
        }
        String limpio = tipoUso.trim().toLowerCase();
        if (!limpio.equals("urbana") && !limpio.equals("deportiva") && !limpio.equals("todoterreno")) {
            throw new IllegalArgumentException("El tipo de uso debe ser urbana, deportiva o todoterreno.");
        }
        this.tipoUso = tipoUso.trim().toLowerCase();
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoServicio() {
        double costo = COSTO_BASE;
        if (cilindrada > 250) {
            costo += RECARGO_CILINDRADA;
        }
        return costo;
    }
}
