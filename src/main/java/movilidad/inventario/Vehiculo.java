package movilidad.inventario;

import movilidad.common.TipoVehiculo;
import movilidad.common.EstadoVehiculo;

public class Vehiculo {
    private String id;
    private TipoVehiculo tipo;
    private EstadoVehiculo estado;
    private int nivelBateria;
    private Estacion estacionActual;

    public Vehiculo(String id, TipoVehiculo tipo, int nivelBateria) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del vehículo no puede ser nulo o vacío");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de vehículo no puede ser nulo");
        }
        if (nivelBateria < 0 || nivelBateria > 100) {
            throw new IllegalArgumentException("El nivel de batería debe estar entre 0 y 100");
        }
        
        this.id = id;
        this.tipo = tipo;
        this.nivelBateria = nivelBateria;
        this.estado = EstadoVehiculo.DISPONIBLE;
        this.estacionActual = null;
    }

    public String getId() {
        return id;
    }

    public TipoVehiculo getTipo() {
        return tipo;
    }

    public EstadoVehiculo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVehiculo estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo");
        }
        this.estado = estado;
    }

    public int getNivelBateria() {
        return nivelBateria;
    }

    public void setNivelBateria(int nivelBateria) {
        if (nivelBateria < 0 || nivelBateria > 100) {
            throw new IllegalArgumentException("El nivel de batería debe estar entre 0 y 100");
        }
        this.nivelBateria = nivelBateria;
    }

    public Estacion getEstacionActual() {
        return estacionActual;
    }

    public void setEstacionActual(Estacion estacionActual) {
        this.estacionActual = estacionActual;
    }

    public boolean estaDisponible() {
        return estado == EstadoVehiculo.DISPONIBLE && estacionActual != null;
    }

    public void enviarAMantenimiento() {
        this.estado = EstadoVehiculo.EN_MANTENIMIENTO;
        if (estacionActual != null) {
            estacionActual.retirarVehiculo(this);
        }
    }

    public void sacarDeMantenimiento() {
        if (estado == EstadoVehiculo.EN_MANTENIMIENTO) {
            this.estado = EstadoVehiculo.DISPONIBLE;
        }
    }

    public boolean puedeSerAlquilado() {
        return estado == EstadoVehiculo.DISPONIBLE && estacionActual != null;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "id='" + id + '\'' +
                ", tipo=" + tipo +
                ", estado=" + estado +
                ", nivelBateria=" + nivelBateria +
                ", estacionActual=" + (estacionActual != null ? estacionActual.getCodigo() : "null") +
                '}';
    }
}