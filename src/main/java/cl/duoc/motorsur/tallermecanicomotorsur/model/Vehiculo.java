package cl.duoc.motorsur.tallermecanicomotorsur.model;

public abstract class Vehiculo {

    private String patente;
    private int idTipo;
    private int idEstado;
    private String rut;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private int kilometraje;

    protected Vehiculo(String patente, int idTipo, int idEstado, String rut,
                       String marca, String modelo, int anioFabricacion, int kilometraje) {
        setPatente(patente);
        setIdTipo(idTipo);
        setIdEstado(idEstado);
        setRut(rut);
        setMarca(marca);
        setModelo(modelo);
        setAnioFabricacion(anioFabricacion);
        setKilometraje(kilometraje);
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        if (patente == null || patente.isEmpty()) {
            throw new IllegalArgumentException("La patente no puede estar vacia");
        }
        if (patente.trim().length() > 6) {
            throw new IllegalArgumentException("La patente no puede tener mas de 6 caracteres.");
        }
        this.patente = patente.trim().toUpperCase();
    }

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) {
        if (idTipo <= 0) {
            throw new IllegalArgumentException("El id del tipo de vehiculo debe ser mayor a 0.");
        }
        this.idTipo = idTipo;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int idEstado) {
        if (idEstado <= 0) {
            throw new IllegalArgumentException("El id del estado del vehiculo debe ser mayor a 0.");
        }
        this.idEstado = idEstado;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isEmpty()) {
            throw new IllegalArgumentException("El rut no puede estar vacio");
        }
        if (rut.trim().length() > 12) {
            throw new IllegalArgumentException("El rut no puede ser mayor a 12 caracteres.");
        }
        this.rut = rut.trim();
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacia");
        }
        if (marca.trim().length() > 50) {
            throw new IllegalArgumentException("La marca no puede tener mas de 50 caracteres");
        }
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isEmpty()) {
            throw new IllegalArgumentException("El modelo no puede estar vacio");
        }
        if (modelo.trim().length() > 50) {
            throw new IllegalArgumentException("El modelo no puede tener mas de 50 caracteres");
        }
        this.modelo = modelo.trim();
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        if (anioFabricacion < 1980 || anioFabricacion > 2026) {
            throw new IllegalArgumentException("El anio de fabricacion debe estar entre 1980 y 2026.");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        if (kilometraje < 0) {
            throw new IllegalArgumentException("El kilometraje no puede ser negativo.");
        }
        this.kilometraje = kilometraje;
    }

    public abstract String getTipo();

    public abstract double calcularCostoServicio();

}
