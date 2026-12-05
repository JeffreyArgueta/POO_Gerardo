# Solución paso a paso: Diagrama de secuencia — Registrar población

Carpeta: `POO_P3_1530_Par_E1_Diseno_RegistrarPoblacion`.

## 1. Qué se pide

El diagrama de secuencia de **Registrar población** (actor: Supervisor). Es el caso de uso que *extiende* a «Registrar escuela»: parte de una **escuela ya seleccionada**.

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `Supervisor` | actor | ejecuta el caso de uso |
| `FrmRegistrarPoblacion` | interfaz | datos y mensajes |
| `ControladorPoblacion` | controlador | coordina el flujo |
| `NivelEducativo` | modelo | catálogo que se consulta (estático) |
| `Escuela` | modelo | la escuela seleccionada; guarda sus poblaciones |
| `Poblacion` | modelo | clase asociación entre `Escuela` y `NivelEducativo` (lleva `cantidad`) |

## 3. Cómo se lee el enunciado

- "seleccionar el nivel educativo… e indicar la cantidad" → una `Poblacion` por nivel.
- "Agregará tantas poblaciones por nivel como sea necesario" → `loop`.
- `Poblacion` es una **clase asociación**: no puede existir sin escuela ni nivel, por eso su constructor recibe ambos.

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Sup as Supervisor
    participant Pant as FrmRegistrarPoblacion
    participant Ctrl as ControladorPoblacion
    participant Nivel as NivelEducativo
    participant Escuela as Escuela
    participant Poblacion as Poblacion

    Note over Sup,Escuela: La escuela ya fue seleccionada en Registrar escuela
    Sup->>Pant: abrirRegistroPoblacion()
    Pant->>Ctrl: obtenerNivelesEducativos()
    Ctrl->>Nivel: static obtenerTodos()
    Nivel-->>Ctrl: lista de niveles
    Ctrl-->>Pant: lista de niveles
    Pant-->>Sup: mostrarNiveles(nombres)
    loop por cada nivel educativo a registrar
        Sup->>Pant: seleccionarNivel(codigoNivel) e ingresarCantidad(cantidad)
        Sup->>Pant: agregar()
        Pant->>Ctrl: agregarPoblacion(codigoEscuela, codigoNivel, cantidad)
        Ctrl->>Ctrl: validarCantidad(cantidad)
        alt cantidad invalida (menor o igual a 0)
            Ctrl-->>Pant: mensaje de cantidad invalida
            Pant-->>Sup: mostrarMensaje("La cantidad debe ser mayor que 0")
        else cantidad valida
            Ctrl->>Escuela: static buscarPorCodigo(codigoEscuela)
            Escuela-->>Ctrl: escuela
            Ctrl->>Nivel: static buscarPorCodigo(codigoNivel)
            Nivel-->>Ctrl: nivel
            Ctrl->>Escuela: existePoblacion(nivel)
            Escuela-->>Ctrl: boolean
            alt nivel ya registrado en la escuela
                Ctrl-->>Pant: mensaje de error
                Pant-->>Sup: mostrarMensaje("El nivel ya tiene poblacion registrada")
            else nivel nuevo para la escuela
                Ctrl->>Poblacion: new Poblacion(cantidad, escuela, nivel)
                Ctrl->>Escuela: agregarPoblacion(poblacion)
                Ctrl->>Poblacion: guardar()
                alt error al guardar
                    Poblacion-->>Ctrl: excepcion
                    Ctrl-->>Pant: mensaje de error
                    Pant-->>Sup: mostrarMensaje("No se pudo guardar la poblacion")
                else guardado correcto
                    Poblacion-->>Ctrl: confirmacion
                    Ctrl-->>Pant: confirmacion
                    Pant-->>Sup: mostrarPoblacion(nivel, cantidad)
                end
            end
        end
    end
    Sup->>Pant: finalizar()
    Pant-->>Sup: mostrarMensaje("Poblaciones registradas correctamente")
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorPoblacion` | `obtenerNivelesEducativos()` | instancia | lista de niveles para elegir |
| `ControladorPoblacion` | `agregarPoblacion(codigoEscuela, codigoNivel, cantidad)` | instancia | valida, crea y guarda una población |
| `ControladorPoblacion` | `validarCantidad(cantidad)` | instancia (privada) | la cantidad debe ser mayor que 0 |
| `NivelEducativo` | `obtenerTodos()`, `buscarPorCodigo(codigo)` | **static** | consultas |
| `Escuela` | `buscarPorCodigo(codigoEscuela)` | **static** | recupera la escuela seleccionada |
| `Escuela` | `existePoblacion(nivel)` | instancia | evita repetir el nivel en la misma escuela |
| `Escuela` | `agregarPoblacion(poblacion)` | instancia | agrega a la lista de la escuela |
| `Poblacion` | `new Poblacion(cantidad, escuela, nivel)` | instancia | crea la clase asociación |
| `Poblacion` | `guardar()` | instancia | almacena la población |

## Flujos alternativos modelados

- **Cantidad inválida** (menor o igual a 0).
- **Nivel ya registrado** en esa escuela.
- **Error al guardar**.

## Decisiones

- Al terminar cada iteración la población queda guardada: así, si el supervisor se detiene a mitad, no se pierde lo ya capturado.
- La regla "una población por nivel y escuela" es una suposición razonable para una clase asociación; si el profesor permite repetir niveles, basta quitar el `alt` de `existePoblacion`.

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
