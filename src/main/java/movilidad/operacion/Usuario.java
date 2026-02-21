package movilidad.operacion;

import movilidad.common.TipoMedioPago;

public class Usuario {
    private String id;
    private String nombre;
    private TipoMedioPago medioPago;

    public Usuario(String id, String nombre, TipoMedioPago medioPago) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del usuario no puede ser nulo o vacío");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío");
        }
        if (medioPago == null) {
            throw new IllegalArgumentException("El medio de pago no puede ser nulo");
        }
        
        this.id = id;
        this.nombre = nombre;
        this.medioPago = medioPago;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoMedioPago getMedioPago() {
        return medioPago;
    }

    public void setMedioPago(TipoMedioPago medioPago) {
        if (medioPago == null) {
            throw new IllegalArgumentException("El medio de pago no puede ser nulo");
        }
        this.medioPago = medioPago;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", medioPago=" + medioPago +
                '}';
    }
}