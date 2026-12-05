# Solución paso a paso: Diagrama de secuencia — Registrar reserva de cancha

Carpeta: `PRACTICAS/P3_Diseno_01_ReservaCancha`. Es un ejercicio de **tipo P3 – Diseño**; se resuelve igual que `POO_P3_1310_Impar_E1_Diseno_RegistrarOrden`.

## 1. Qué se pide

El diagrama de secuencia de **Registrar reserva** (actor: Recepcionista). «Consultar canchas» es un `extend` de este caso de uso (se usa para elegir cada cancha).

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `Recepcionista` | actor | ejecuta el caso de uso |
| `FrmRegistrarReserva` | interfaz | datos y mensajes |
| `ControladorReserva` | controlador | coordina el flujo |
| `Usuario` | modelo | el empleado se conoce por el usuario con sesión |
| `Cliente` | modelo | se busca por DUI (estático) |
| `Reserva` | modelo | se crea al validar el cliente y se guarda al final |
| `Cancha` | modelo | se busca y se verifica su disponibilidad |
| `DetalleReserva` | modelo | clase asociación reserva-cancha (fecha, hora, horas y subtotal) |

## 3. Cálculos y reglas del enunciado

- **Subtotal** = tarifa por hora × cantidad de horas (`DetalleReserva.calcularSubtotal`).
- **Total** = suma de subtotales (`Reserva.calcularTotal`).
- **Disponibilidad**: la decide la cancha (`Cancha.estaDisponible(fecha, horaInicio, horas)`), porque es quien conoce los horarios ya reservados en sus detalles.

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Rec as Recepcionista
    participant Pant as FrmRegistrarReserva
    participant Ctrl as ControladorReserva
    participant Usuario as Usuario
    participant Cliente as Cliente
    participant Reserva as Reserva
    participant Cancha as Cancha
    participant Detalle as DetalleReserva

    Rec->>Pant: digitarDui(dui)
    Pant->>Ctrl: buscarCliente(dui)
    Ctrl->>Ctrl: validarDui(dui)
    alt DUI invalido
        Ctrl-->>Pant: mensaje de DUI invalido
        Pant-->>Rec: mostrarMensaje("DUI invalido")
    else DUI valido
        Ctrl->>Cliente: static buscarPorDui(dui)
        Cliente-->>Ctrl: cliente (o null)
        alt cliente no encontrado
            Ctrl-->>Pant: null
            Pant-->>Rec: mostrarMensaje("Cliente no encontrado")
        else cliente encontrado
            Ctrl->>Usuario: getEmpleado()
            Usuario-->>Ctrl: empleado
            Ctrl->>Reserva: new Reserva(cliente, empleado)
            Ctrl-->>Pant: cliente
            Pant-->>Rec: mostrarDatosCliente(nombre, telefono)
            loop por cada cancha a reservar
                opt consultar canchas (extend)
                    Rec->>Pant: consultarCanchas(criterio)
                    Pant->>Ctrl: buscarCanchas(criterio)
                    Ctrl->>Cancha: static buscarPorNombre(criterio)
                    Cancha-->>Ctrl: lista de canchas
                    Ctrl-->>Pant: lista de canchas
                end
                Rec->>Pant: seleccionarCancha(codigo), indicarFecha(fecha), horaInicio(hora) y horas(cantidad)
                Pant->>Ctrl: agregarCancha(codigo, fecha, horaInicio, horas)
                Ctrl->>Cancha: static buscarPorCodigo(codigo)
                Cancha-->>Ctrl: cancha
                Ctrl->>Cancha: estaDisponible(fecha, horaInicio, horas)
                Cancha-->>Ctrl: boolean
                alt cancha no disponible
                    Ctrl-->>Pant: false
                    Pant-->>Rec: mostrarMensaje("Cancha no disponible en ese horario")
                else cancha disponible
                    Ctrl->>Reserva: agregarDetalle(cancha, fecha, horaInicio, horas)
                    Reserva->>Detalle: new DetalleReserva(cancha, fecha, horaInicio, horas)
                    Detalle->>Detalle: calcularSubtotal() tarifa por hora por horas
                    Reserva->>Reserva: agregar detalle a la lista
                    Ctrl-->>Pant: detalle agregado
                    Pant-->>Rec: mostrarDetalle(cancha, fecha, horas, subtotal)
                end
            end
            Rec->>Pant: registrarReserva()
            Pant->>Ctrl: registrarReserva()
            alt reserva sin canchas
                Ctrl-->>Pant: mensaje de error
                Pant-->>Rec: mostrarMensaje("Debe agregar al menos una cancha")
            else reserva con canchas
                Ctrl->>Reserva: calcularTotal() suma de subtotales
                Reserva-->>Ctrl: total
                Ctrl->>Reserva: guardar()
                alt error al guardar
                    Reserva-->>Ctrl: excepcion
                    Ctrl-->>Pant: mensaje de error
                    Pant-->>Rec: mostrarMensaje("No se pudo registrar la reserva")
                else guardado correcto
                    Reserva-->>Ctrl: numero de reserva
                    Ctrl-->>Pant: confirmacion
                    Pant-->>Rec: mostrarMensaje("Reserva registrada, total = total")
                end
            end
        end
    end
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorReserva` | `buscarCliente(dui)` | instancia | valida el DUI, busca el cliente y crea la reserva |
| `ControladorReserva` | `validarDui(dui)` | instancia (privada) | valida el formato del DUI |
| `ControladorReserva` | `buscarCanchas(criterio)` | instancia | flujo del `extend` Consultar canchas |
| `ControladorReserva` | `agregarCancha(codigo, fecha, horaInicio, horas)` | instancia | verifica disponibilidad y agrega el detalle |
| `ControladorReserva` | `registrarReserva()` | instancia | calcula el total y guarda |
| `Cliente` | `buscarPorDui(dui)` | **static** | devuelve el cliente o `null` |
| `Cancha` | `buscarPorNombre(criterio)`, `buscarPorCodigo(codigo)` | **static** | consultas |
| `Cancha` | `estaDisponible(fecha, horaInicio, horas)` | instancia | `true` si no hay reservas que se traslapen |
| `Usuario` | `getEmpleado()` | instancia | empleado que registra la reserva |
| `Reserva` | `new Reserva(cliente, empleado)` | instancia | crea la reserva (fecha actual) |
| `Reserva` | `agregarDetalle(cancha, fecha, horaInicio, horas)` | instancia | crea el detalle y lo agrega a la lista |
| `Reserva` | `calcularTotal()` | instancia | suma de subtotales |
| `Reserva` | `guardar()` | instancia | almacena la reserva |
| `DetalleReserva` | `new DetalleReserva(cancha, fecha, horaInicio, horas)` | instancia | crea el detalle |
| `DetalleReserva` | `calcularSubtotal()` | instancia | tarifa por hora × horas |

## Flujos alternativos modelados

- **DUI inválido** y **cliente no encontrado** ("Cliente no encontrado").
- **Cancha no disponible en ese horario**: se muestra el mensaje y **no** se agrega el detalle.
- **Repetir** por cada cancha: `loop`. **Consultar canchas**: `opt` dentro del `loop` (es un `extend`).
- **Reserva sin canchas** al registrar (suposición razonable: no tiene sentido guardar una reserva vacía; la multiplicidad es `1..*`).
- **Error al guardar**.

## Decisiones

- La reserva se crea apenas se valida el cliente, y el empleado sale de `Usuario.getEmpleado()`; así lo indica el enunciado.
- El modelo muestra `Cliente "1" -- "0..*" Reserva` y `Empleado "1" -- "0..*" Reserva`: por eso el constructor recibe ambos.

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
