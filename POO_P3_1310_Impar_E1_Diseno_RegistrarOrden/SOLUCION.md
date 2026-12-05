# Solución paso a paso: Diagrama de secuencia — Registrar orden de servicio

Carpeta: `POO_P3_1310_Impar_E1_Diseno_RegistrarOrden`.

## 1. Qué se pide

El diagrama de secuencia de **Registrar orden de servicio** (actor: Recepcionista). «Consultar repuestos» es un `extend` del caso de uso (se usa para elegir cada repuesto).

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `Recepcionista` | actor | ejecuta el caso de uso |
| `FrmRegistrarOrden` | interfaz | datos y mensajes |
| `ControladorOrden` | controlador | coordina el flujo |
| `Usuario` | modelo | el enunciado dice que el empleado se conoce por el usuario con sesión |
| `Vehiculo` | modelo | se busca por placa (estático) |
| `OrdenServicio` | modelo | se crea al validar la placa y se guarda al final |
| `Repuesto` | modelo | se busca, se valida la existencia y se descuenta |
| `DetalleOrden` | modelo | clase asociación orden-repuesto (cantidad y subtotal) |

## 3. Cálculos del enunciado

- **Subtotal** = precio × cantidad (`DetalleOrden.calcularSubtotal`).
- **Total** = suma de subtotales (`OrdenServicio.calcularTotal`).
- **Existencia**: se verifica *antes* de agregar y se descuenta *después* de agregar.

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Rec as Recepcionista
    participant Pant as FrmRegistrarOrden
    participant Ctrl as ControladorOrden
    participant Usuario as Usuario
    participant Vehiculo as Vehiculo
    participant Orden as OrdenServicio
    participant Repuesto as Repuesto
    participant Detalle as DetalleOrden

    Rec->>Pant: digitarPlaca(placa)
    Pant->>Ctrl: buscarVehiculo(placa)
    Ctrl->>Vehiculo: static buscarPorPlaca(placa)
    Vehiculo-->>Ctrl: vehiculo (o null)
    alt placa no valida o vehiculo no encontrado
        Ctrl-->>Pant: null
        Pant-->>Rec: mostrarMensaje("Vehiculo no encontrado")
    else vehiculo encontrado
        Ctrl->>Usuario: getEmpleado()
        Usuario-->>Ctrl: empleado
        Ctrl->>Orden: new OrdenServicio(vehiculo, empleado)
        Ctrl-->>Pant: vehiculo
        Pant-->>Rec: mostrarDatosVehiculo(marca, modelo, propietario)
        loop por cada repuesto a agregar
            opt consultar repuestos (extend)
                Rec->>Pant: consultarRepuestos(criterio)
                Pant->>Ctrl: buscarRepuestos(criterio)
                Ctrl->>Repuesto: static buscarPorNombre(criterio)
                Repuesto-->>Ctrl: lista de repuestos
                Ctrl-->>Pant: lista de repuestos
            end
            Rec->>Pant: seleccionarRepuesto(codigo) e indicarCantidad(cantidad)
            Pant->>Ctrl: agregarRepuesto(codigo, cantidad)
            Ctrl->>Repuesto: static buscarPorCodigo(codigo)
            Repuesto-->>Ctrl: repuesto
            Ctrl->>Repuesto: tieneExistencia(cantidad)
            Repuesto-->>Ctrl: boolean
            alt existencia insuficiente
                Ctrl-->>Pant: false
                Pant-->>Rec: mostrarMensaje("Existencia insuficiente")
            else existencia suficiente
                Ctrl->>Orden: agregarDetalle(repuesto, cantidad)
                Orden->>Detalle: new DetalleOrden(repuesto, cantidad)
                Detalle->>Detalle: calcularSubtotal() precio por cantidad
                Orden->>Orden: agregar detalle a la lista
                Ctrl->>Repuesto: descontarExistencia(cantidad)
                Ctrl-->>Pant: detalle agregado
                Pant-->>Rec: mostrarDetalle(repuesto, cantidad, subtotal)
            end
        end
        Rec->>Pant: registrarOrden()
        Pant->>Ctrl: registrarOrden()
        Ctrl->>Orden: calcularTotal() suma de subtotales
        Orden-->>Ctrl: total
        Ctrl->>Orden: guardar()
        alt error al guardar
            Orden-->>Ctrl: excepcion
            Ctrl-->>Pant: mensaje de error
            Pant-->>Rec: mostrarMensaje("No se pudo registrar la orden")
        else guardado correcto
            Orden-->>Ctrl: numero de orden
            Ctrl-->>Pant: confirmacion
            Pant-->>Rec: mostrarMensaje("Orden registrada, total = total")
        end
    end
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorOrden` | `buscarVehiculo(placa)` | instancia | busca el vehículo y crea la orden |
| `ControladorOrden` | `buscarRepuestos(criterio)` | instancia | flujo del `extend` Consultar repuestos |
| `ControladorOrden` | `agregarRepuesto(codigo, cantidad)` | instancia | valida existencia, agrega y descuenta |
| `ControladorOrden` | `registrarOrden()` | instancia | calcula el total y guarda |
| `Vehiculo` | `buscarPorPlaca(placa)` | **static** | devuelve el vehículo o `null` |
| `Repuesto` | `buscarPorNombre(criterio)`, `buscarPorCodigo(codigo)` | **static** | consultas |
| `Repuesto` | `tieneExistencia(cantidad)` | instancia | `existencia >= cantidad` |
| `Repuesto` | `descontarExistencia(cantidad)` | instancia | `existencia -= cantidad` |
| `Usuario` | `getEmpleado()` | instancia | empleado que registra la orden |
| `OrdenServicio` | `new OrdenServicio(vehiculo, empleado)` | instancia | crea la orden (fecha actual) |
| `OrdenServicio` | `agregarDetalle(repuesto, cantidad)` | instancia | crea el detalle y lo agrega a la lista |
| `OrdenServicio` | `calcularTotal()` | instancia | suma de subtotales |
| `OrdenServicio` | `guardar()` | instancia | almacena la orden |
| `DetalleOrden` | `new DetalleOrden(repuesto, cantidad)` | instancia | crea el detalle |
| `DetalleOrden` | `calcularSubtotal()` | instancia | precio × cantidad |

## Flujos alternativos modelados

- **Placa inválida o vehículo no encontrado**.
- **Existencia insuficiente**: se muestra "Existencia insuficiente" y **no** se agrega ni se descuenta.
- **Repetir** el proceso por cada repuesto: `loop`.
- **Consultar repuestos** como `opt` dentro del `loop` (es un `extend`).
- **Error al guardar**.

## Decisiones

- La orden se crea apenas se valida la placa (así lo indica el enunciado), y el empleado sale de `Usuario.getEmpleado()`.
- El diagrama de clases muestra `Vehiculo "1" -- "0..*" OrdenServicio` y `Empleado "1" -- "0..*" OrdenServicio`: por eso el constructor recibe ambos.

## Cómo construir tú mismo un diagrama así (método)

1. **Subraya en el enunciado cada acción** del actor y cada respuesta del sistema: cada subrayado es un mensaje.
2. **Coloca las columnas** de izquierda a derecha: actor, pantalla (interfaz), controlador, clases del modelo.
3. **Pantalla y controlador**: la pantalla solo recoge datos y muestra mensajes; el controlador coordina y decide. La pantalla nunca habla directo con el modelo.
4. **Modelo**: las consultas son `static` (no hay objeto todavía, se llaman con el nombre de la clase). Los almacenamientos crean el objeto con `new` y luego lo guardan.
5. **Cada decisión del enunciado** ("si es válido", "si no se encuentra", "si es insuficiente") es un fragmento `alt`. Lo que se repite es un `loop`. Lo opcional (casos de uso `extend`) es un `opt`.
6. **Las operaciones que salen** de las flechas son los métodos de las clases: la tabla de arriba los resume. Eso es lo que pide el enunciado ("encontrando las operaciones").

## Cómo ver el diagrama

No hay nada que compilar. Opciones (cualquiera sirve):

```bash
# 1. Pegar el contenido de diagrama_secuencia.mmd en https://mermaid.live
# 2. En VS Code: abrir SOLUCION.md y usar la vista previa de Markdown (con la extensión "Markdown Preview Mermaid Support")
# 3. Generar una imagen por línea de comandos (requiere Node.js)
npx -y @mermaid-js/mermaid-cli -i diagrama_secuencia.mmd -o diagrama_secuencia.svg
```

El enunciado pide entregar el diagrama en **Astah Community**. Este diagrama sirve como guía: en Astah crea un *Sequence Diagram*, arrastra las clases como líneas de vida (el actor como *Actor*) y repite los mensajes en el mismo orden. Los fragmentos `alt`, `opt` y `loop` son *Combined Fragments*.
