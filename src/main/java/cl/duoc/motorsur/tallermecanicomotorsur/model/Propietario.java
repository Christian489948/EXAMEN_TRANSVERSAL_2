package cl.duoc.motorsur.tallermecanicomotorsur.model;

public class Propietario {

    private String rut;
    private String nombreCompleto;
    private String telefono;

    public Propietario(String rut, String nombreCompleto, String telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isEmpty()) {
            throw new IllegalArgumentException("El rut no puede estar vacio");
        }
        if (rut.length() > 12){
            throw new IllegalArgumentException("El rut no puede ser mayor a 12 caracteres.");
        }
        this.rut = rut.trim();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (nombreCompleto.length() > 100) {
            throw new IllegalArgumentException("El nombre completo no puede tener mas de 100 caracteres");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío.");
        }
        if (telefono.length() > 9) {
            throw new IllegalArgumentException("El numero de telefono no puede tener mas de 9 digitos");
        }
        this.telefono = telefono.trim();
    }

}
