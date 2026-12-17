package cl.duoc.motorsur.tallermecanicomotorsur.model;

public class Auto extends Vehiculo{

    public static final String TIPO = "Auto";
    private static final double COSTO_BASE = 45000.0;
    private static final double RECARGO_DIESEL = 12000.0;
    private static final double DESCUENTO_ELECTRICO = 10000.0;

    private int cantidadPuertas;
    private String combustible;

    public Auto(String patente, int idTipo, int idEstado, String rut,
                String marca, String modelo, int anioFabricacion, int kilometraje,
                int cantidadPuertas, String combustible) {
        super(patente, idTipo, idEstado, rut, marca, modelo, anioFabricacion, kilometraje);
        setCantidadPuertas(cantidadPuertas);
        setCombustible(combustible);
    }

    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    public void setCantidadPuertas(int cantidadPuertas) {
        if (cantidadPuertas < 2 || cantidadPuertas > 5) {
            throw new IllegalArgumentException("La cantidad de puertas debe estar entre 2 y 5.");
        }
        this.cantidadPuertas = cantidadPuertas;
    }

    public String getCombustible() {
        return combustible;
    }

    public void setCombustible(String combustible) {
        if (combustible == null || combustible.isEmpty()) {
            throw new IllegalArgumentException("El combustible no puede estar vacio");
        }
        if (combustible.trim().length() > 20) {
            throw new IllegalArgumentException("El combustible no puede tener mas de 20 caracteres");
        }
        this.combustible = combustible.trim();
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoServicio() {
        double costo = COSTO_BASE;
        if (combustible != null) {
            String tipoCombustible = combustible.trim().toLowerCase();
            if (tipoCombustible.equals("diésel") || tipoCombustible.equals("diesel")) {
                costo += RECARGO_DIESEL;
            } else if (tipoCombustible.equals("eléctrico") || tipoCombustible.equals("electrico")) {
                costo -= DESCUENTO_ELECTRICO;
            }
        }
        return costo;
    }
}
