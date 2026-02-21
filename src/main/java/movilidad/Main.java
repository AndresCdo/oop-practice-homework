package movilidad;

import movilidad.common.*;
import movilidad.inventario.*;
import movilidad.operacion.*;
import movilidad.tarificacion.CalculadoraCosto;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE MOVILIDAD URBANA (BICIS/SCOOTERS) ===\n");
        
        try {
            // 1. Inicializar servicios
            InventarioService inventarioService = new InventarioService();
            OperacionService operacionService = new OperacionService(inventarioService);
            
            // 2. Crear estaciones
            System.out.println("1. Creando estaciones...");
            Estacion estacionCentro = new Estacion("EST-001", "Plaza Central", 10);
            Estacion estacionNorte = new Estacion("EST-002", "Zona Norte", 8);
            Estacion estacionSur = new Estacion("EST-003", "Zona Sur", 12);
            
            inventarioService.agregarEstacion(estacionCentro);
            inventarioService.agregarEstacion(estacionNorte);
            inventarioService.agregarEstacion(estacionSur);
            
            System.out.println("   Estaciones creadas: " + inventarioService.getTotalEstaciones());
            
            // 3. Crear vehículos y asignar a estaciones
            System.out.println("\n2. Creando vehículos...");
            Vehiculo bici1 = new Vehiculo("VH-001", TipoVehiculo.BICICLETA, 85);
            Vehiculo bici2 = new Vehiculo("VH-002", TipoVehiculo.BICICLETA, 45);
            Vehiculo scooter1 = new Vehiculo("VH-003", TipoVehiculo.SCOOTER, 30);
            Vehiculo scooter2 = new Vehiculo("VH-004", TipoVehiculo.SCOOTER, 15);
            Vehiculo scooter3 = new Vehiculo("VH-005", TipoVehiculo.SCOOTER, 90);
            
            inventarioService.agregarVehiculo(bici1, estacionCentro);
            inventarioService.agregarVehiculo(bici2, estacionCentro);
            inventarioService.agregarVehiculo(scooter1, estacionNorte);
            inventarioService.agregarVehiculo(scooter2, estacionNorte);
            inventarioService.agregarVehiculo(scooter3, estacionSur);
            
            System.out.println("   Vehículos creados: " + inventarioService.getTotalVehiculos());
            System.out.println("   Vehículos en Plaza Central: " + estacionCentro.getVehiculos().size());
            System.out.println("   Vehículos en Zona Norte: " + estacionNorte.getVehiculos().size());
            System.out.println("   Vehículos en Zona Sur: " + estacionSur.getVehiculos().size());
            
            // 4. Registrar usuarios
            System.out.println("\n3. Registrando usuarios...");
            Usuario usuario1 = new Usuario("USR-001", "Ana Gómez", TipoMedioPago.TARJETA_CREDITO);
            Usuario usuario2 = new Usuario("USR-002", "Carlos Ruiz", TipoMedioPago.BILLETERA_VIRTUAL);
            
            operacionService.registrarUsuario(usuario1);
            operacionService.registrarUsuario(usuario2);
            
            System.out.println("   Usuarios registrados: " + operacionService.getTodosUsuarios().size());
            
            // 5. Mostrar vehículos disponibles
            System.out.println("\n4. Vehículos disponibles en Plaza Central:");
            for (Vehiculo v : inventarioService.getVehiculosDisponiblesEnEstacion(estacionCentro)) {
                System.out.println("   - " + v.getId() + " (" + v.getTipo() + ", batería: " + v.getNivelBateria() + "%)");
            }
            
            // 6. Operación: Iniciar alquiler
            System.out.println("\n5. Operación: Iniciar alquiler");
            Alquiler alquiler1 = operacionService.iniciarAlquiler(usuario1, bici1, estacionCentro);
            System.out.println("   Alquiler iniciado: " + alquiler1.getId());
            System.out.println("   Usuario: " + alquiler1.getUsuario().getNombre());
            System.out.println("   Vehículo: " + alquiler1.getVehiculo().getId());
            System.out.println("   Estación origen: " + alquiler1.getEstacionOrigen().getCodigo());
            System.out.println("   Estado: " + (alquiler1.estaActivo() ? "ACTIVO" : "FINALIZADO"));
            
            // 7. Verificar que el vehículo ya no está en la estación
            System.out.println("\n6. Verificando disponibilidad después del alquiler:");
            System.out.println("   Vehículos disponibles en Plaza Central: " + 
                inventarioService.getVehiculosDisponiblesEnEstacion(estacionCentro).size());
            System.out.println("   Estado del vehículo alquilado: " + bici1.getEstado());
            
            // 8. Operación: Finalizar alquiler (simular después de unos minutos)
            System.out.println("\n7. Operación: Finalizar alquiler");
            System.out.println("   Esperando 2 segundos (simulando duración del viaje)...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            double costo = operacionService.finalizarAlquiler(alquiler1, estacionNorte);
            System.out.println("   Alquiler finalizado en estación: " + estacionNorte.getCodigo());
            System.out.println("   Costo total: $" + String.format("%.2f", costo));
            System.out.println("   Duración: " + alquiler1.calcularDuracionMinutos() + " minutos");
            System.out.println("   Estado del alquiler: " + (alquiler1.estaActivo() ? "ACTIVO" : "FINALIZADO"));
            
            // 9. Verificar que el vehículo está en la nueva estación
            System.out.println("\n8. Verificando ubicación del vehículo:");
            System.out.println("   Vehículo " + bici1.getId() + " ahora en estación: " + 
                (bici1.getEstacionActual() != null ? bici1.getEstacionActual().getCodigo() : "NINGUNA"));
            System.out.println("   Vehículos en Zona Norte: " + estacionNorte.getVehiculos().size());
            
            // 10. Operación: Enviar vehículo a mantenimiento
            System.out.println("\n9. Operación: Enviar vehículo a mantenimiento");
            scooter2.enviarAMantenimiento();
            System.out.println("   Vehículo " + scooter2.getId() + " enviado a mantenimiento");
            System.out.println("   Estado: " + scooter2.getEstado());
            System.out.println("   ¿Puede ser alquilado? " + scooter2.puedeSerAlquilado());
            
            // 11. Intentar alquilar vehículo en mantenimiento (debe fallar)
            System.out.println("\n10. Intentando alquilar vehículo en mantenimiento:");
            try {
                Alquiler alquiler2 = operacionService.iniciarAlquiler(usuario2, scooter2, estacionNorte);
                System.out.println("   ERROR: No debería haber podido alquilar");
            } catch (IllegalStateException e) {
                System.out.println("   Correcto: " + e.getMessage());
            }
            
            // 12. Mostrar resumen final
            System.out.println("\n=== RESUMEN FINAL ===");
            System.out.println("Total estaciones: " + inventarioService.getTotalEstaciones());
            System.out.println("Total vehículos: " + inventarioService.getTotalVehiculos());
            System.out.println("Total usuarios: " + operacionService.getTodosUsuarios().size());
            System.out.println("Total alquileres: " + operacionService.getTodosAlquileres().size());
            
            System.out.println("\n=== DEMOSTRACIÓN COMPLETADA EXITOSAMENTE ===");
            
        } catch (Exception e) {
            System.err.println("Error durante la ejecución: " + e.getMessage());
            e.printStackTrace();
        }
    }
}