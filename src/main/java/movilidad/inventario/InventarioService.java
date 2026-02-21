package movilidad.inventario;

import java.util.*;

public class InventarioService {
    private Map<String, Estacion> estaciones;
    private Map<String, Vehiculo> vehiculos;

    public InventarioService() {
        this.estaciones = new HashMap<>();
        this.vehiculos = new HashMap<>();
    }

    public void agregarEstacion(Estacion estacion) {
        if (estacion == null) {
            throw new IllegalArgumentException("La estación no puede ser nula");
        }
        if (estaciones.containsKey(estacion.getCodigo())) {
            throw new IllegalArgumentException("Ya existe una estación con el código: " + estacion.getCodigo());
        }
        estaciones.put(estacion.getCodigo(), estacion);
    }

    public boolean agregarVehiculo(Vehiculo vehiculo, Estacion estacion) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        if (estacion == null) {
            throw new IllegalArgumentException("La estación no puede ser nula");
        }
        if (vehiculos.containsKey(vehiculo.getId())) {
            throw new IllegalArgumentException("Ya existe un vehículo con el ID: " + vehiculo.getId());
        }
        
        boolean agregado = estacion.agregarVehiculo(vehiculo);
        if (agregado) {
            vehiculos.put(vehiculo.getId(), vehiculo);
        }
        return agregado;
    }

    public Estacion buscarEstacionPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede ser nulo o vacío");
        }
        return estaciones.get(codigo);
    }

    public Vehiculo buscarVehiculoPorId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede ser nulo o vacío");
        }
        return vehiculos.get(id);
    }

    public List<Vehiculo> getVehiculosDisponiblesEnEstacion(Estacion estacion) {
        if (estacion == null) {
            throw new IllegalArgumentException("La estación no puede ser nula");
        }
        
        List<Vehiculo> disponibles = new ArrayList<>();
        for (Vehiculo vehiculo : estacion.getVehiculos()) {
            if (vehiculo.estaDisponible()) {
                disponibles.add(vehiculo);
            }
        }
        return disponibles;
    }

    public boolean moverVehiculo(Vehiculo vehiculo, Estacion estacionDestino) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        if (estacionDestino == null) {
            throw new IllegalArgumentException("La estación destino no puede ser nula");
        }
        if (estacionDestino.estaLlena()) {
            return false;
        }
        
        Estacion estacionActual = vehiculo.getEstacionActual();
        if (estacionActual != null) {
            estacionActual.retirarVehiculo(vehiculo);
        }
        
        return estacionDestino.agregarVehiculo(vehiculo);
    }

    public Collection<Estacion> getTodasEstaciones() {
        return new ArrayList<>(estaciones.values());
    }

    public Collection<Vehiculo> getTodosVehiculos() {
        return new ArrayList<>(vehiculos.values());
    }

    public int getTotalEstaciones() {
        return estaciones.size();
    }

    public int getTotalVehiculos() {
        return vehiculos.size();
    }
}