# Solución paso a paso: Diagrama de secuencia — Registrar préstamo

Carpeta: `POO_P3_1420_Impar_E1_Diseno_RegistrarPrestamo`.

## 1. Qué se pide

El diagrama de secuencia de **Registrar préstamo** (actor: UsuarioBiblioteca). El enunciado menciona "Registrar orden de servicio" por un error de copia: el caso de uso es el préstamo.

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `UsuarioBiblioteca` | actor | quien pide el préstamo |
| `FrmRegistrarPrestamo` | interfaz | datos y mensajes |
| `ControladorPrestamo` | controlador | coordina el flujo |
| `Usuario` | modelo | usuario de la biblioteca con sesión iniciada |
| `Prestamo` | modelo | se crea con `Prestamo()` (fecha actual), se completa y se guarda |
| `Libro` | modelo | lista de disponibles y búsqueda por código |
| `Ejemplar` | modelo | el ejemplar concreto que se presta (cambia de estado) |

## 3. Cómo se lee el enunciado

1. "registrará el préstamo con los datos del usuario y la fecha actual" → `new Prestamo()` + `setUsuario`.
2. "mostrará el título de todos los libros disponibles" → consulta estática `Libro.obtenerDisponibles()`.
3. "selecciona el libro y la fecha de devolución" → `agregarLibro(codigo, fecha)`.
4. "busca el libro y selecciona un ejemplar disponible" → `Libro.obtenerEjemplarDisponible()`.
5. "establece la fecha de devolución" → `Prestamo.setFechaLimite`.
6. "presionando el botón guardar" → `guardar()`.

Cada préstamo tiene **un** ejemplar (multiplicidad `Prestamo "0..1" -- "1" Ejemplar`), y un usuario puede tener varios préstamos.

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Usu as UsuarioBiblioteca
    participant Pant as FrmRegistrarPrestamo
    participant Ctrl as ControladorPrestamo
    participant Usuario as Usuario
    participant Prestamo as Prestamo
    participant Libro as Libro
    participant Ejemplar as Ejemplar

    Usu->>Pant: solicitarPrestamo()
    Pant->>Ctrl: iniciarPrestamo(identificadorUsuario)
    Ctrl->>Usuario: static buscarPorIdentificador(identificador)
    Usuario-->>Ctrl: usuario
    Ctrl->>Prestamo: new Prestamo()
    Note right of Prestamo: fecha = fecha actual
    Ctrl->>Prestamo: setUsuario(usuario)
    Ctrl->>Libro: static obtenerDisponibles()
    Libro-->>Ctrl: lista de libros con ejemplares disponibles
    Ctrl-->>Pant: lista de libros
    alt no hay libros disponibles
        Pant-->>Usu: mostrarMensaje("No hay libros disponibles")
    else hay libros disponibles
        Pant-->>Usu: mostrarTitulosLibros(titulos)
        Usu->>Pant: seleccionarLibro(codigo) y seleccionarFechaDevolucion(fecha)
        Pant->>Ctrl: agregarLibro(codigoLibro, fechaDevolucion)
        Ctrl->>Ctrl: validarFechaDevolucion(fecha)
        alt fecha de devolucion invalida
            Ctrl-->>Pant: mensaje de fecha invalida
            Pant-->>Usu: mostrarMensaje("Fecha de devolucion invalida")
        else fecha valida
            Ctrl->>Libro: static buscarPorCodigo(codigoLibro)
            Libro-->>Ctrl: libro
            Ctrl->>Libro: obtenerEjemplarDisponible()
            Libro-->>Ctrl: ejemplar (o null)
            alt sin ejemplar disponible
                Ctrl-->>Pant: null
                Pant-->>Usu: mostrarMensaje("No hay ejemplares disponibles")
            else ejemplar disponible
                Ctrl->>Prestamo: setEjemplar(ejemplar)
                Ctrl->>Prestamo: setFechaLimite(fechaDevolucion)
                Ctrl->>Ejemplar: setEstado(PRESTADO)
                Ctrl-->>Pant: prestamo
                Pant-->>Usu: mostrarResumen(titulo, numeroEjemplar, fechaLimite)
                Usu->>Pant: guardar()
                Pant->>Ctrl: guardarPrestamo()
                Ctrl->>Prestamo: guardar()
                alt error al guardar
                    Prestamo-->>Ctrl: excepcion
                    Ctrl->>Ejemplar: setEstado(DISPONIBLE)
                    Ctrl-->>Pant: mensaje de error
                    Pant-->>Usu: mostrarMensaje("No se pudo guardar el prestamo")
                else guardado correcto
                    Prestamo-->>Ctrl: confirmacion
                    Ctrl-->>Pant: confirmacion
                    Pant-->>Usu: mostrarMensaje("Prestamo registrado correctamente")
                end
            end
        end
    end
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorPrestamo` | `iniciarPrestamo(identificadorUsuario)` | instancia | crea el préstamo y carga los libros disponibles |
| `ControladorPrestamo` | `agregarLibro(codigoLibro, fechaDevolucion)` | instancia | asigna ejemplar y fecha límite |
| `ControladorPrestamo` | `validarFechaDevolucion(fecha)` | instancia (privada) | la fecha debe ser posterior a la actual |
| `ControladorPrestamo` | `guardarPrestamo()` | instancia | guarda el préstamo |
| `Usuario` | `buscarPorIdentificador(identificador)` | **static** | usuario con sesión |
| `Libro` | `obtenerDisponibles()`, `buscarPorCodigo(codigo)` | **static** | consultas |
| `Libro` | `obtenerEjemplarDisponible()` | instancia | primer ejemplar con estado DISPONIBLE, o `null` |
| `Prestamo` | `new Prestamo()` | instancia | fecha = fecha actual |
| `Prestamo` | `setUsuario`, `setEjemplar`, `setFechaLimite` | instancia | completan el préstamo |
| `Prestamo` | `guardar()` | instancia | almacena el préstamo |
| `Ejemplar` | `setEstado(estado)` | instancia | PRESTADO al asignarlo; DISPONIBLE si falla el guardado |

## Flujos alternativos modelados

- **No hay libros disponibles**.
- **Fecha de devolución inválida**.
- **Sin ejemplar disponible** para el libro elegido.
- **Error al guardar**: se devuelve el ejemplar a DISPONIBLE.

## Decisiones

- Solo se presta **un libro por préstamo**, por eso no hay `loop`; para otro libro se inicia otro préstamo.
- No aparecen `Devolucion`, `Multa` ni `Autor`: no intervienen en este caso de uso.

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
