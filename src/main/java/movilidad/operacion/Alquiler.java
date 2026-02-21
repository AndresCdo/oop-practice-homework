package movilidad.operacion;

import movilidad.inventario.Estacion;
import movilidad.inventario.Vehiculo;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Alquiler {
    private String id;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Estacion estacionOrigen;
    private Estacion estacionDestino;
    private double costoTotal;
    private boolean activo;
    private Vehiculo vehiculo;
    private Usuario usuario;

    public Alquiler(String id, Usuario usuario, Vehiculo vehiculo, Estacion estacionOrigen) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del alquiler no puede ser nulo o vacío");
        }
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        if (estacionOrigen == null) {
            throw new IllegalArgumentException("La estación de origen no puede ser nula");
        }
        if (!vehiculo.puedeSerAlquilado()) {
            throw new IllegalStateException("El vehículo no está disponible para alquiler");
        }
        
        this.id = id;
        this.usuario = usuario;
        this.vehiculo = vehiculo;
        this.estacionOrigen = estacionOrigen;
        this.fechaInicio = LocalDateTime.now();
        this.activo = true;
        this.fechaFin = null;
        this.estacionDestino = null;
        this.costoTotal = 0.0;
        
        vehiculo.setEstado(movilidad.common.EstadoVehiculo.EN_USO);
        estacionOrigen.retirarVehiculo(vehiculo);
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public Estacion getEstacionOrigen() {
        return estacionOrigen;
    }

    public Estacion getEstacionDestino() {
        return estacionDestino;
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    public boolean estaActivo() {
        return activo;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void finalizar(Estacion estacionDestino) {
        if (!activo) {
            throw new IllegalStateException("El alquiler ya ha sido finalizado");
        }
        if (estacionDestino == null) {
            throw new IllegalArgumentException("La estación de destino no puede ser nula");
        }
        if (estacionDestino.estaLlena()) {
            throw new IllegalStateException("La estación de destino está llena, no se puede devolver el vehículo");
        }
        
        this.fechaFin = LocalDateTime.now();
        this.estacionDestino = estacionDestino;
        this.activo = false;
        
        vehiculo.setEstado(movilidad.common.EstadoVehiculo.DISPONIBLE);
        vehiculo.setEstacionActual(estacionDestino);
        estacionDestino.agregarVehiculo(vehiculo);
    }

    public void setCostoTotal(double costoTotal) {
        if (costoTotal < 0) {
            throw new IllegalArgumentException("El costo total no puede ser negativo");
        }
        this.costoTotal = costoTotal;
    }

    public long calcularDuracionMinutos() {
        if (fechaFin == null) {
            return ChronoUnit.MINUTES.between(fechaInicio, LocalDateTime.now());
        }
        return ChronoUnit.MINUTES.between(fechaInicio, fechaFin);
    }

    @Override
    public String toString() {
        return "Alquiler{" +
                "id='" + id + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", activo=" + activo +
                ", costoTotal=" + costoTotal +
                ", usuario=" + usuario.getId() +
                ", vehiculo=" + vehiculo.getId() +
                ", estacionOrigen=" + estacionOrigen.getCodigo() +
                ", estacionDestino=" + (estacionDestino != null ? estacionDestino.getCodigo() : "null") +
                '}';
    }
}