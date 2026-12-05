# Solución paso a paso: Agencia de viajes (itinerario)

Tipo **P4 – interfaz + contenedor** (como Restaurante). Paquete `poo.viajes`, código en `src/main/java/poo/viajes/`.

## 1. Leer el diagrama

| Elemento | Qué es | Pista |
|---|---|---|
| `Asegurable` | interfaz | firma `contratarSeguro(double)` |
| `Boleto` | abstracta | `calcularPrecioFinal()*` abstracto |
| `BoletoBus`, `BoletoAvion` | hijas | `BoletoAvion` además implementa `Asegurable` |
| `Itinerario` | contenedor | `Itinerario --> * Boleto`: lista de boletos |

Es la misma estructura que el ejercicio de la tienda con otro dominio.

## 2. Orden de escritura

1. `Asegurable`. 2. `Boleto`. 3. `BoletoBus`. 4. `BoletoAvion`. 5. `Itinerario`. 6. `MainViajes`.

## 3. Decisiones clave

### Precios
- Bus: `precioBase * 1.05` (constante `FACTOR_TERMINAL`). `5 * 1.05` da `5.25`.
- Avión: `precioBase + TASA_AEROPUERTO + costoSeguro`. Sin seguro, `costoSeguro` vale 0 (valor por defecto de `double`): 300 + 15 = `315.0`; con seguro 25: `340.0`.

### `contratarSeguro`
La descripción dice "no se contrata" si ya hay seguro o el costo no es mayor que 0, pero la salida esperada muestra una excepción para `-5` y para `10` (cuando ya había 25). Por eso se lanza `IllegalArgumentException`:
```java
if (this.costoSeguro > 0 || costoSeguro <= 0) throw new IllegalArgumentException("No se puede contratar el seguro");
this.costoSeguro = costoSeguro;
```
- El costo debe ser **mayor que 0** (estricto): `costoSeguro <= 0` es inválido.
- El parámetro y el atributo se llaman igual, por eso se usa `this.costoSeguro` para el atributo.

### `Itinerario`
- `agregarBoleto(null)` lanza `"El boleto no existe"`.
- `calcularTotal` suma `calcularPrecioFinal()` de cada boleto, en orden: `5.25 + 8.4 + 340 + 135 = 488.65`.
- `toString`: `Pasajero: Sofía Reyes, Cantidad de boletos: 4`.

### `toString` de boletos
`Boleto`: `Destino: X, Precio base: Y`. `BoletoAvion` agrega `, Costo seguro: 25.0`. `BoletoBus` no sobrescribe nada porque no tiene atributos propios.

## 4. El Main

Secciones `=== calcularPrecioFinal ===`, `=== contratarSeguro ===` y `=== itinerario y polimorfismo ===`. Casos inválidos en `try/catch` con `ERROR` si no se lanzó la excepción.

## 5. Pruebas

`ViajesTest` (9 tests): precios, `Asegurable`, seguros inválidos (-5, 0 y segundo seguro), `agregarBoleto(null)` y total del itinerario.

## 6. Comandos para ver el resultado

Requisitos: JDK 25 y Maven. Ejecuta todo **desde la carpeta de este ejercicio** (donde está `pom.xml`).

```bash
mvn compile                 # compila el código
mvn test                    # corre las pruebas unitarias
mvn compile exec:java       # ejecuta el Main e imprime la salida esperada
```

Para ver solo la salida del programa: `mvn -q compile exec:java`. Compárala con la sección **Salida esperada** del `README.md`: debe ser idéntica (la solución se verificó así). Los avisos `WARNING: sun.misc.Unsafe...` de Maven con JDK 25 se pueden ignorar. Para entregar, ejecuta `mvn clean` y comprime la carpeta.

## 7. Cómo estudiarlo

1. Lee el diagrama del `README.md` e intenta dibujar las clases en papel.
2. Escribe tú las clases sin mirar y compara con `src/main/java`.
3. Cambia una fórmula y mira qué test falla.
