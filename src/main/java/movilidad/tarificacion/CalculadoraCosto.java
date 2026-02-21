package movilidad.tarificacion;

import movilidad.operacion.Alquiler;
import movilidad.inventario.Vehiculo;
import java.time.LocalDateTime;

public class CalculadoraCosto {
    public static final double TARIFA_POR_MINUTO = 0.10;
    public static final double PENALIZACION_BATERIA_BAJA = 1.50;
    public static final double PENALIZACION_FUERA_HORARIO = 2.00;
    public static final int UMBRAL_BATERIA_BAJA = 20;
    public static final int HORA_INICIO_NORMAL = 6;
    public static final int HORA_FIN_NORMAL = 22;

    public double calcularCosto(Alquiler alquiler, Vehiculo vehiculo) {
        if (alquiler == null) {
            throw new IllegalArgumentException("El alquiler no puede ser nulo");
        }
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        
        long duracionMinutos = alquiler.calcularDuracionMinutos();
        if (duracionMinutos < 0) {
            throw new IllegalStateException("La duración no puede ser negativa");
        }
        
        double costoBase = duracionMinutos * TARIFA_POR_MINUTO;
        
        costoBase = aplicarPenalizacionBateriaBaja(costoBase, vehiculo.getNivelBateria());
        
        if (alquiler.getFechaFin() != null) {
            costoBase = aplicarPenalizacionFueraHorario(costoBase, alquiler.getFechaFin().getHour());
        }
        
        return Math.max(0, costoBase);
    }

    public double aplicarPenalizacionBateriaBaja(double costoBase, int nivelBateria) {
        if (nivelBateria < UMBRAL_BATERIA_BAJA) {
            return costoBase + PENALIZACION_BATERIA_BAJA;
        }
        return costoBase;
    }

    public double aplicarPenalizacionFueraHorario(double costoBase, int horaDevolucion) {
        if (horaDevolucion < HORA_INICIO_NORMAL || horaDevolucion >= HORA_FIN_NORMAL) {
            return costoBase + PENALIZACION_FUERA_HORARIO;
        }
        return costoBase;
    }

    public static double getTarifaPorMinuto() {
        return TARIFA_POR_MINUTO;
    }

    public static double getPenalizacionBateriaBaja() {
        return PENALIZACION_BATERIA_BAJA;
    }

    public static double getPenalizacionFueraHorario() {
        return PENALIZACION_FUERA_HORARIO;
    }
}