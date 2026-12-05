# Solución paso a paso: Diagrama de secuencia — Registrar donación

Carpeta: `POO_P3_1310_Par_E1_Diseno_RegistrarDonacion`.

## 1. Qué se pide

El diagrama de secuencia de **Registrar donación** (actor: Voluntario). «Consultar productos» es un `extend`.

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `Voluntario` | actor | ejecuta el caso de uso |
| `FrmRegistrarDonacion` | interfaz | datos y mensajes |
| `ControladorDonacion` | controlador | coordina el flujo |
| `Usuario` | modelo | da el voluntario con sesión iniciada |
| `Donante` | modelo | se busca por DUI (estático) |
| `Donacion` | modelo | se crea al validar el DUI y se guarda al final |
| `Producto` | modelo | se busca, se valida su vigencia y sube su existencia |
| `DetalleDonacion` | modelo | clase asociación donación-producto (cantidad y vencimiento) |

## 3. Regla de vigencia

Entre la fecha actual y la fecha de vencimiento deben haber **al menos `diasVigenciaMinima` días**. Esa decisión pertenece al producto (tiene el dato), por eso es `Producto.validarVigencia(fechaVencimiento)`. Si no se cumple: "Producto próximo a vencer". Si se cumple: se agrega el detalle y `Producto.aumentarExistencia(cantidad)`.

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Vol as Voluntario
    participant Pant as FrmRegistrarDonacion
    participant Ctrl as ControladorDonacion
    participant Usuario as Usuario
    participant Donante as Donante
    participant Donacion as Donacion
    participant Producto as Producto
    participant Detalle as DetalleDonacion

    Vol->>Pant: digitarDui(dui)
    Pant->>Ctrl: buscarDonante(dui)
    Ctrl->>Ctrl: validarDui(dui)
    alt DUI invalido
        Ctrl-->>Pant: mensaje de DUI invalido
        Pant-->>Vol: mostrarMensaje("DUI invalido")
    else DUI valido
        Ctrl->>Donante: static buscarPorDui(dui)
        Donante-->>Ctrl: donante (o null)
        alt donante no encontrado
            Ctrl-->>Pant: null
            Pant-->>Vol: mostrarMensaje("Donante no encontrado")
        else donante encontrado
            Ctrl->>Usuario: getVoluntario()
            Usuario-->>Ctrl: voluntario
            Ctrl->>Donacion: new Donacion(donante, voluntario)
            Ctrl-->>Pant: donante
            Pant-->>Vol: mostrarNombreDonante(nombre)
            loop por cada producto a donar
                opt consultar productos (extend)
                    Vol->>Pant: consultarProductos(criterio)
                    Pant->>Ctrl: buscarProductos(criterio)
                    Ctrl->>Producto: static buscarPorNombre(criterio)
                    Producto-->>Ctrl: lista de productos
                    Ctrl-->>Pant: lista de productos
                end
                Vol->>Pant: seleccionarProducto(codigo), indicarCantidad(cantidad) y fechaVencimiento(fecha)
                Pant->>Ctrl: agregarProducto(codigo, cantidad, fechaVencimiento)
                Ctrl->>Producto: static buscarPorCodigo(codigo)
                Producto-->>Ctrl: producto
                Ctrl->>Producto: validarVigencia(fechaVencimiento)
                Producto-->>Ctrl: boolean
                alt vigencia insuficiente
                    Ctrl-->>Pant: false
                    Pant-->>Vol: mostrarMensaje("Producto proximo a vencer")
                else vigencia suficiente
                    Ctrl->>Donacion: agregarDetalle(producto, cantidad, fechaVencimiento)
                    Donacion->>Detalle: new DetalleDonacion(producto, cantidad, fechaVencimiento)
                    Ctrl->>Producto: aumentarExistencia(cantidad)
                    Ctrl-->>Pant: detalle agregado
                    Pant-->>Vol: mostrarDetalle(producto, cantidad, fechaVencimiento)
                end
            end
            Vol->>Pant: registrarDonacion()
            Pant->>Ctrl: registrarDonacion()
            Ctrl->>Donacion: guardar()
            alt error al guardar
                Donacion-->>Ctrl: excepcion
                Ctrl-->>Pant: mensaje de error
                Pant-->>Vol: mostrarMensaje("No se pudo registrar la donacion")
            else guardado correcto
                Donacion-->>Ctrl: numero de donacion
                Ctrl-->>Pant: confirmacion
                Pant-->>Vol: mostrarMensaje("Donacion registrada correctamente")
            end
        end
    end
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorDonacion` | `buscarDonante(dui)` | instancia | valida el DUI, busca el donante y crea la donación |
| `ControladorDonacion` | `validarDui(dui)` | instancia (privada) | valida el formato del DUI |
| `ControladorDonacion` | `buscarProductos(criterio)` | instancia | flujo del `extend` |
| `ControladorDonacion` | `agregarProducto(codigo, cantidad, fechaVencimiento)` | instancia | valida vigencia, agrega y aumenta existencia |
| `ControladorDonacion` | `registrarDonacion()` | instancia | guarda la donación |
| `Donante` | `buscarPorDui(dui)` | **static** | devuelve el donante o `null` |
| `Producto` | `buscarPorNombre(criterio)`, `buscarPorCodigo(codigo)` | **static** | consultas |
| `Producto` | `validarVigencia(fechaVencimiento)` | instancia | días hasta el vencimiento >= vigencia mínima |
| `Producto` | `aumentarExistencia(cantidad)` | instancia | `existencia += cantidad` |
| `Usuario` | `getVoluntario()` | instancia | voluntario que registra |
| `Donacion` | `new Donacion(donante, voluntario)` | instancia | crea la donación |
| `Donacion` | `agregarDetalle(producto, cantidad, fechaVencimiento)` | instancia | crea el detalle y lo agrega |
| `Donacion` | `guardar()` | instancia | almacena la donación |
| `DetalleDonacion` | `new DetalleDonacion(producto, cantidad, fechaVencimiento)` | instancia | crea el detalle |

## Flujos alternativos modelados

- **DUI inválido** y **donante no encontrado**.
- **Producto próximo a vencer**: no se agrega ni cambia la existencia.
- **Repetir** por cada producto: `loop`. **Consultar productos**: `opt` (el `extend`).
- **Error al guardar**.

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
