# Solución paso a paso: Diagrama de secuencia — Registrar encomienda

Carpeta: `POO_P3_1420_Par_E1_Diseno_RegistrarDonacion`.

## 1. Qué se pide

El diagrama de secuencia de **Registrar encomienda** (actor: Empleado). El enunciado dice "Registrar donación" por un error de copia: el caso de uso es registrar encomienda. Incluye dos veces **Buscar Cliente** (remitente y destinatario).

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `Empleado` | actor | ejecuta el caso de uso |
| `FrmRegistrarEncomienda` | interfaz | datos y mensajes |
| `ControladorEncomienda` | controlador | coordina el flujo |
| `Cliente` | modelo | se busca por identificador (estático), dos veces |
| `Encomienda` | modelo | se crea con número de guía, fecha y estado REGISTRADA |
| `Paquete` | modelo | los crea la propia `Encomienda` (composición `1` a `1..*`) |

## 3. Detalles del enunciado

- La guía la **genera el sistema** (`Encomienda.generarNumeroGuia()`), no la digita el empleado.
- "traslada los datos a la encomienda para que cree el objeto correspondiente": el controlador **no** hace `new Paquete`; llama a `encomienda.agregarPaquete(...)` y es la encomienda quien crea el `Paquete` (composición).
- Debe haber **al menos un paquete** (`1..*`).

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Emp as Empleado
    participant Pant as FrmRegistrarEncomienda
    participant Ctrl as ControladorEncomienda
    participant Cliente as Cliente
    participant Encomienda as Encomienda
    participant Paquete as Paquete

    Emp->>Pant: solicitarRegistrarEncomienda()
    Note over Emp,Cliente: Incluye el caso de uso Buscar Cliente (remitente)
    Emp->>Pant: ingresarIdentificadorRemitente(identificador)
    Pant->>Ctrl: buscarRemitente(identificador)
    Ctrl->>Cliente: static buscarPorIdentificador(identificador)
    Cliente-->>Ctrl: remitente (o null)
    alt remitente no encontrado
        Ctrl-->>Pant: null
        Pant-->>Emp: mostrarMensaje("Remitente no encontrado")
    else remitente encontrado
        Ctrl-->>Pant: remitente
        Pant-->>Emp: mostrarCliente(nombre)
        Note over Emp,Cliente: Incluye el caso de uso Buscar Cliente (destinatario)
        Emp->>Pant: ingresarIdentificadorDestinatario(identificador)
        Pant->>Ctrl: buscarDestinatario(identificador)
        Ctrl->>Cliente: static buscarPorIdentificador(identificador)
        Cliente-->>Ctrl: destinatario (o null)
        alt destinatario no encontrado
            Ctrl-->>Pant: null
            Pant-->>Emp: mostrarMensaje("Destinatario no encontrado")
        else destinatario encontrado
            Ctrl-->>Pant: destinatario
            Pant-->>Emp: mostrarCliente(nombre)
            Pant->>Ctrl: crearEncomienda()
            Ctrl->>Encomienda: static generarNumeroGuia()
            Encomienda-->>Ctrl: numeroGuia
            Ctrl->>Encomienda: new Encomienda(numeroGuia, remitente, destinatario)
            Note right of Encomienda: fechaRegistro = fecha actual, estado = REGISTRADA
            loop por cada paquete de la encomienda
                Emp->>Pant: ingresarDatosPaquete(numero, contenido, pesoKg)
                Pant->>Ctrl: agregarPaquete(numero, contenido, pesoKg)
                alt datos invalidos (peso <= 0 o contenido vacio)
                    Ctrl-->>Pant: mensaje de datos invalidos
                    Pant-->>Emp: mostrarMensaje("Datos del paquete invalidos")
                else datos validos
                    Ctrl->>Encomienda: agregarPaquete(numero, contenido, pesoKg)
                    Encomienda->>Paquete: new Paquete(numero, contenido, pesoKg)
                    Encomienda->>Encomienda: agregar paquete a la lista
                    Ctrl-->>Pant: paquete agregado
                    Pant-->>Emp: mostrarPaquete(numero, contenido, pesoKg)
                end
            end
            Emp->>Pant: confirmarDatos() y guardar()
            Pant->>Ctrl: guardarEncomienda()
            alt sin paquetes registrados
                Ctrl-->>Pant: mensaje de error
                Pant-->>Emp: mostrarMensaje("Debe registrar al menos un paquete")
            else con paquetes
                Ctrl->>Encomienda: guardar()
                alt error al guardar
                    Encomienda-->>Ctrl: excepcion
                    Ctrl-->>Pant: mensaje de error
                    Pant-->>Emp: mostrarMensaje("No se pudo guardar la encomienda")
                else guardado correcto
                    Encomienda-->>Ctrl: numeroGuia
                    Ctrl-->>Pant: confirmacion
                    Pant-->>Emp: mostrarMensaje("Encomienda registrada, guia = numeroGuia")
                end
            end
        end
    end
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorEncomienda` | `buscarRemitente(id)`, `buscarDestinatario(id)` | instancia | cada uno ejecuta Buscar Cliente |
| `ControladorEncomienda` | `crearEncomienda()` | instancia | genera la guía y crea la encomienda |
| `ControladorEncomienda` | `agregarPaquete(numero, contenido, pesoKg)` | instancia | valida y traslada los datos |
| `ControladorEncomienda` | `guardarEncomienda()` | instancia | exige al menos un paquete y guarda |
| `Cliente` | `buscarPorIdentificador(identificador)` | **static** | devuelve el cliente o `null` |
| `Encomienda` | `generarNumeroGuia()` | **static** | número de guía único |
| `Encomienda` | `new Encomienda(numeroGuia, remitente, destinatario)` | instancia | fecha actual y estado REGISTRADA |
| `Encomienda` | `agregarPaquete(numero, contenido, pesoKg)` | instancia | crea el `Paquete` y lo agrega a su lista |
| `Encomienda` | `guardar()` | instancia | almacena la encomienda con sus paquetes |
| `Paquete` | `new Paquete(numero, contenido, pesoKg)` | instancia | crea el paquete |

## Flujos alternativos modelados

- **Remitente no encontrado** y **destinatario no encontrado**.
- **Datos de paquete inválidos** (dentro del `loop`).
- **Sin paquetes** al guardar.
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
