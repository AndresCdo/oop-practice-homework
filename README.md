# Sistema de Movilidad Urbana

Implementación del ejercicio 2: Sistema de bicis/scooters compartidos.

## Descripción

Sistema de gestión de movilidad urbana que permite el alquiler de vehículos compartidos (bicicletas y scooters) entre estaciones.

## Requisitos

- Java 11+
- Maven 3.6+

## Compilación

```bash
mvn clean compile
```

## Ejecución

```bash
mvn exec:java
```

## Pruebas

```bash
mvn test
```

## Estructura del Proyecto

```
src/main/java/movilidad/
├── Main.java                 # Punto de entrada
├── common/                   # Enums y tipos comunes
├── inventario/               # Gestión de vehículos y estaciones
├── operacion/               # Lógica de alquileres
└── tarificacion/            # Cálculo de costos
```

## Documentación

- `movilidad.puml` - Diagrama UML del sistema de movilidad
- `streaming.puml` - Diagrama de flujo de datos
- `uml_1.pdf`, `uml_2.pdf` - Documentación UML adicional
