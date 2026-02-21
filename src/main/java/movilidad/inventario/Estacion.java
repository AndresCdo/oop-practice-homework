package movilidad.inventario;

import movilidad.inventario.Vehiculo;
import java.util.ArrayList;
import java.util.List;

public class Estacion {
    private String codigo;
    private String ubicacion;
    private int capacidad;
    private List<Vehiculo> vehiculos;

    public Estacion(String codigo, String ubicacion, int capacidad) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de la estación no puede ser nulo o vacío");
        }
        if (ubicacion == null || ubicacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La ubicación no puede ser nula o vacía");
        }
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a cero");
        }
        
        this.codigo = codigo;
        this.ubicacion = ubicacion;
        this.capacidad = capacidad;
        this.vehiculos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public List<Vehiculo> getVehiculos() {
        return new ArrayList<>(vehiculos);
    }

    public boolean agregarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        if (estaLlena()) {
            return false;
        }
        if (vehiculos.contains(vehiculo)) {
            return false;
        }
        vehiculos.add(vehiculo);
        vehiculo.setEstacionActual(this);
        return true;
    }

    public boolean retirarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        boolean removido = vehiculos.remove(vehiculo);
        if (removido) {
            vehiculo.setEstacionActual(null);
        }
        return removido;
    }

    public boolean estaLlena() {
        return vehiculos.size() >= capacidad;
    }

    public int getEspaciosDisponibles() {
        return capacidad - vehiculos.size();
    }

    public boolean contieneVehiculo(Vehiculo vehiculo) {
        return vehiculos.contains(vehiculo);
    }

    @Override
    public String toString() {
        return "Estacion{" +
                "codigo='" + codigo + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", capacidad=" + capacidad +
                ", vehiculos=" + vehiculos.size() +
                '}';
    }
}