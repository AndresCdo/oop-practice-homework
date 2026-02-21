package movilidad.operacion;

import movilidad.inventario.InventarioService;
import movilidad.inventario.Vehiculo;
import movilidad.inventario.Estacion;
import movilidad.tarificacion.CalculadoraCosto;
import java.util.*;

public class OperacionService {
    private Map<String, Alquiler> alquileres;
    private Map<String, Usuario> usuarios;
    private InventarioService inventarioService;
    private CalculadoraCosto calculadoraCosto;

    public OperacionService(InventarioService inventarioService) {
        this.alquileres = new HashMap<>();
        this.usuarios = new HashMap<>();
        this.inventarioService = inventarioService;
        this.calculadoraCosto = new CalculadoraCosto();
    }

    public void registrarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        if (usuarios.containsKey(usuario.getId())) {
            throw new IllegalArgumentException("Ya existe un usuario con el ID: " + usuario.getId());
        }
        usuarios.put(usuario.getId(), usuario);
    }

    public Alquiler iniciarAlquiler(Usuario usuario, Vehiculo vehiculo, Estacion estacionOrigen) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        if (estacionOrigen == null) {
            throw new IllegalArgumentException("La estación de origen no puede ser nula");
        }
        if (!usuarios.containsKey(usuario.getId())) {
            throw new IllegalArgumentException("El usuario no está registrado en el sistema");
        }
        if (!vehiculo.puedeSerAlquilado()) {
            throw new IllegalStateException("El vehículo no está disponible para alquiler");
        }
        if (!estacionOrigen.contieneVehiculo(vehiculo)) {
            throw new IllegalArgumentException("El vehículo no se encuentra en la estación de origen");
        }

        String alquilerId = generarIdAlquiler();
        Alquiler alquiler = new Alquiler(alquilerId, usuario, vehiculo, estacionOrigen);
        alquileres.put(alquilerId, alquiler);
        
        return alquiler;
    }

    public double finalizarAlquiler(Alquiler alquiler, Estacion estacionDestino) {
        if (alquiler == null) {
            throw new IllegalArgumentException("El alquiler no puede ser nulo");
        }
        if (estacionDestino == null) {
            throw new IllegalArgumentException("La estación de destino no puede ser nula");
        }
        if (!alquileres.containsKey(alquiler.getId())) {
            throw new IllegalArgumentException("El alquiler no existe en el sistema");
        }
        if (!alquiler.estaActivo()) {
            throw new IllegalStateException("El alquiler ya ha sido finalizado");
        }

        alquiler.finalizar(estacionDestino);
        
        double costo = calculadoraCosto.calcularCosto(alquiler, alquiler.getVehiculo());
        alquiler.setCostoTotal(costo);
        
        return costo;
    }

    public List<Alquiler> getAlquileresActivosPorUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        
        List<Alquiler> activos = new ArrayList<>();
        for (Alquiler alquiler : alquileres.values()) {
            if (alquiler.estaActivo() && alquiler.getUsuario().getId().equals(usuario.getId())) {
                activos.add(alquiler);
            }
        }
        return activos;
    }

    public List<Alquiler> getAlquileresPorUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }
        
        List<Alquiler> resultado = new ArrayList<>();
        for (Alquiler alquiler : alquileres.values()) {
            if (alquiler.getUsuario().getId().equals(usuario.getId())) {
                resultado.add(alquiler);
            }
        }
        return resultado;
    }

    public Alquiler buscarAlquilerPorId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede ser nulo o vacío");
        }
        return alquileres.get(id);
    }

    public Usuario buscarUsuarioPorId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede ser nulo o vacío");
        }
        return usuarios.get(id);
    }

    public Collection<Usuario> getTodosUsuarios() {
        return new ArrayList<>(usuarios.values());
    }

    public Collection<Alquiler> getTodosAlquileres() {
        return new ArrayList<>(alquileres.values());
    }

    private String generarIdAlquiler() {
        return "ALQ-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public InventarioService getInventarioService() {
        return inventarioService;
    }

    public CalculadoraCosto getCalculadoraCosto() {
        return calculadoraCosto;
    }
}