# Solución paso a paso: Alquiler de vehículos

Proyecto JavaFX + MongoDB, paquete base `poo.pe5` (el mismo del proyecto base de la práctica). Código en `src/main/java/poo/pe5/`.

## 1. Leer el enunciado y el diagrama

| Clase | Rol | Pista |
|---|---|---|
| `Cliente` | Se **busca por DUI** | `obtenerPorDui` |
| `Vehiculo` | Se **busca por placa** | Tiene `tarifaDiaria` y `disponible` |
| `Alquiler` | Lo que se **guarda** | Dos flechas: `clienteId` y `vehiculoId`, más `dias` y `total` |

Diferencia con Paquete/Transferencia: las dos búsquedas son de **entidades distintas**, así que no hay validación de "mismo registro" pero sí una de **disponibilidad**.

## 2. Qué archivos se tocan

| Archivo | Qué haces |
|---|---|
| `bd/MongoDBConnection` | Pegar `initializeCollections` del enunciado y poner tu carnet en `DB_NAME` |
| `model/*` | Atributos, getters/setters y **todo el acceso a Mongo** (consultas y `guardar`) |
| `controller/*` | Leer la interfaz, validar, llamar al modelo y mostrar alertas |
| `view/*.fxml` | Solo agregar `fx:controller` y los `onAction` |
| `MainApp` | Solo el nombre del FXML y el título |

Regla del enunciado: **el controlador nunca usa `MongoCollection` ni `Document`**.

## 3. Orden recomendado

1. `initializeCollections` (`clientes` y `vehiculos`; el Honda Civic no está disponible).
2. `Cliente` y `Vehiculo`, cada uno con su método `obtenerPor...`.
3. `Alquiler`: constantes, `calcularTotal`, `guardar()`.
4. FXML: `#buscarCliente` en el primer botón, `#buscarVehiculo` en el segundo, más `#guardar` y `#cancelar`.
5. `RegistrarAlquilerController`.
6. `MainApp` → `RegistrarAlquiler.fxml`.

## 4. Decisiones clave

### Búsquedas
`find(eq("dui", dui)).first()` devuelve `null` si no existe; el controlador lo traduce a "El cliente no se encuentra." en `lblResultadoCliente`. Lo mismo para la placa. Cada búsqueda empieza dejando su selección en `null` y limpiando campos, así un intento fallido nunca deja datos viejos.

### Vehículo no disponible
Existe pero `disponible == false`: alerta de error y `vehiculoSeleccionado` queda en `null` (no se pueden calcular ni guardar alquileres con él).

### Cálculo con descuento
```java
private static final int DIAS_PARA_DESCUENTO = 7;
private static final double PORCENTAJE_DESCUENTO = 0.10;

public static double calcularTotal(int dias, double tarifaDiaria) {
    double total = dias * tarifaDiaria;
    return dias > DIAS_PARA_DESCUENTO ? total * (1 - PORCENTAJE_DESCUENTO) : total;
}
```
- 3 días con el Yaris (35): `105.00`.
- 7 días: `245.00` (sin descuento: "más de 7").
- 10 días: `350 * 0.9 = 315.00`.

`lblTotal` se actualiza con un *listener* en `txtDias` y también al buscar el vehículo (si primero escribió los días).

### Guardar
El controlador valida (días entero > 0, cliente y vehículo elegidos), arma el `Alquiler` con los dos `ObjectId`, `dias` y `total`, y llama `guardar()`. El modelo verifica de nuevo que haya cliente, vehículo y días > 0.

## Comandos

Necesitas MongoDB en `localhost:27017`, JDK y Maven. Desde la carpeta del ejercicio:

```bash
mvn compile            # compila
mvn clean javafx:run   # abre la ventana
```

Cambia `DB_NAME` en `MongoDBConnection` por tu número de carnet (aquí quedó `RI25001`). Las colecciones y sus datos se crean solos la primera vez.
