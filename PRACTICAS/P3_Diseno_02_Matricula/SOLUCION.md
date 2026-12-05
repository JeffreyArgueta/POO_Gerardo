# Solución paso a paso: Diagrama de secuencia — Registrar matrícula

Carpeta: `PRACTICAS/P3_Diseno_02_Matricula`. Es un ejercicio de **tipo P3 – Diseño** con `include` y `extend`; se resuelve como `POO_P3_1310_Par_E1_Diseno_RegistrarDonacion`, añadiendo un `include`.

## 1. Qué se pide

El diagrama de secuencia de **Registrar matrícula** (actor: Secretaria Académica). Hay dos relaciones distintas:
- **«include» Consultar grupos**: siempre forma parte del flujo (cada vez que se inscribe un grupo se consulta).
- **«extend» Aplicar beca**: solo ocurre si el estudiante tiene beca vigente (por eso es un `opt`).

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `Secretaria Académica` | actor | ejecuta el caso de uso |
| `FrmRegistrarMatricula` | interfaz | datos y mensajes |
| `ControladorMatricula` | controlador | coordina el flujo |
| `Usuario` | modelo | da el empleado con sesión iniciada |
| `Estudiante` | modelo | se busca por carnet (estático) |
| `Matricula` | modelo | se crea al validar el carnet y se guarda al final |
| `Grupo` | modelo | se consulta, se verifica el cupo y se disminuye |
| `Inscripcion` | modelo | clase asociación matrícula-grupo |
| `Beca` | modelo | se busca la beca vigente del estudiante |

## 3. Cálculos y reglas del enunciado

- **Cupo**: se verifica *antes* de inscribir (`Grupo.tieneCupo()`) y se disminuye *después* (`Grupo.disminuirCupo()`).
- **Total** = (suma de créditos de cada materia × costo del crédito) − descuento de la beca. Lo calcula `Matricula.calcularTotal()`.
- **Descuento**: solo si se aplicó la beca (`Matricula.setDescuento(porcentaje)`); si no, queda en 0.

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Sec as Secretaria Academica
    participant Pant as FrmRegistrarMatricula
    participant Ctrl as ControladorMatricula
    participant Usuario as Usuario
    participant Estudiante as Estudiante
    participant Matricula as Matricula
    participant Grupo as Grupo
    participant Inscripcion as Inscripcion
    participant Beca as Beca

    Sec->>Pant: digitarCarnet(carnet)
    Pant->>Ctrl: buscarEstudiante(carnet)
    Ctrl->>Ctrl: validarCarnet(carnet)
    alt carnet invalido
        Ctrl-->>Pant: mensaje de carnet invalido
        Pant-->>Sec: mostrarMensaje("Carnet invalido")
    else carnet valido
        Ctrl->>Estudiante: static buscarPorCarnet(carnet)
        Estudiante-->>Ctrl: estudiante (o null)
        alt estudiante no registrado
            Ctrl-->>Pant: null
            Pant-->>Sec: mostrarMensaje("No se encontro informacion")
        else estudiante encontrado
            Ctrl->>Usuario: getEmpleado()
            Usuario-->>Ctrl: empleado
            Ctrl->>Matricula: new Matricula(estudiante, empleado)
            Note right of Matricula: fecha = fecha actual
            Ctrl-->>Pant: estudiante
            Pant-->>Sec: mostrarDatosEstudiante(nombre, carrera)
            loop por cada grupo a inscribir
                Note over Sec,Grupo: Incluye el caso de uso Consultar grupos
                Sec->>Pant: consultarGrupos(criterio)
                Pant->>Ctrl: buscarGrupos(criterio)
                Ctrl->>Grupo: static buscarPorMateria(criterio)
                Grupo-->>Ctrl: lista de grupos
                Ctrl-->>Pant: lista de grupos
                Sec->>Pant: seleccionarGrupo(codigo)
                Pant->>Ctrl: inscribirGrupo(codigo)
                Ctrl->>Grupo: static buscarPorCodigo(codigo)
                Grupo-->>Ctrl: grupo
                Ctrl->>Grupo: tieneCupo()
                Grupo-->>Ctrl: boolean
                alt grupo sin cupo
                    Ctrl-->>Pant: false
                    Pant-->>Sec: mostrarMensaje("Grupo sin cupo disponible")
                else grupo con cupo
                    Ctrl->>Matricula: agregarInscripcion(grupo)
                    Matricula->>Inscripcion: new Inscripcion(grupo)
                    Matricula->>Matricula: agregar inscripcion a la lista
                    Ctrl->>Grupo: disminuirCupo()
                    Ctrl-->>Pant: inscripcion agregada
                    Pant-->>Sec: mostrarInscripcion(materia, creditos)
                end
            end
            opt aplicar beca (extend)
                Sec->>Pant: aplicarBeca()
                Pant->>Ctrl: aplicarBeca(carnet)
                Ctrl->>Beca: static buscarVigentePorEstudiante(carnet)
                Beca-->>Ctrl: beca (o null)
                alt estudiante sin beca vigente
                    Ctrl-->>Pant: null
                    Pant-->>Sec: mostrarMensaje("El estudiante no tiene beca vigente")
                else beca vigente
                    Ctrl->>Matricula: setDescuento(porcentajeDescuento)
                    Ctrl-->>Pant: descuento aplicado
                    Pant-->>Sec: mostrarDescuento(porcentajeDescuento)
                end
            end
            Sec->>Pant: guardar()
            Pant->>Ctrl: guardarMatricula()
            alt matricula sin inscripciones
                Ctrl-->>Pant: mensaje de error
                Pant-->>Sec: mostrarMensaje("Debe inscribir al menos un grupo")
            else matricula con inscripciones
                Ctrl->>Matricula: calcularTotal() creditos por costo del credito menos descuento
                Matricula-->>Ctrl: total
                Ctrl->>Matricula: guardar()
                alt error al guardar
                    Matricula-->>Ctrl: excepcion
                    Ctrl-->>Pant: mensaje de error
                    Pant-->>Sec: mostrarMensaje("No se pudo guardar la matricula")
                else guardado correcto
                    Matricula-->>Ctrl: numero de matricula
                    Ctrl-->>Pant: confirmacion
                    Pant-->>Sec: mostrarMensaje("Matricula registrada, total = total")
                end
            end
        end
    end
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorMatricula` | `buscarEstudiante(carnet)` | instancia | valida el carnet, busca al estudiante y crea la matrícula |
| `ControladorMatricula` | `validarCarnet(carnet)` | instancia (privada) | valida el formato del carnet |
| `ControladorMatricula` | `buscarGrupos(criterio)` | instancia | caso de uso incluido Consultar grupos |
| `ControladorMatricula` | `inscribirGrupo(codigo)` | instancia | verifica el cupo, inscribe y disminuye el cupo |
| `ControladorMatricula` | `aplicarBeca(carnet)` | instancia | flujo del `extend` Aplicar beca |
| `ControladorMatricula` | `guardarMatricula()` | instancia | calcula el total y guarda |
| `Estudiante` | `buscarPorCarnet(carnet)` | **static** | devuelve el estudiante o `null` |
| `Grupo` | `buscarPorMateria(criterio)`, `buscarPorCodigo(codigo)` | **static** | consultas |
| `Grupo` | `tieneCupo()` | instancia | `cupo > 0` |
| `Grupo` | `disminuirCupo()` | instancia | `cupo -= 1` |
| `Beca` | `buscarVigentePorEstudiante(carnet)` | **static** | devuelve la beca vigente o `null` |
| `Usuario` | `getEmpleado()` | instancia | empleado que registra la matrícula |
| `Matricula` | `new Matricula(estudiante, empleado)` | instancia | crea la matrícula (fecha actual) |
| `Matricula` | `agregarInscripcion(grupo)` | instancia | crea la inscripción y la agrega |
| `Matricula` | `setDescuento(porcentaje)` | instancia | registra el descuento de la beca |
| `Matricula` | `calcularTotal()` | instancia | créditos × costo del crédito − descuento |
| `Matricula` | `guardar()` | instancia | almacena la matrícula |
| `Inscripcion` | `new Inscripcion(grupo)` | instancia | crea la inscripción |

## Flujos alternativos modelados

- **Carnet inválido** y **estudiante no registrado** ("No se encontró información").
- **Grupo sin cupo**: se muestra "Grupo sin cupo disponible" y no se inscribe ni se disminuye el cupo.
- **Repetir** por cada grupo: `loop`, con Consultar grupos dentro (es un `include`, no es opcional).
- **Estudiante sin beca vigente** dentro del `opt` de Aplicar beca.
- **Matrícula sin inscripciones** al guardar (suposición razonable: la multiplicidad es `1..*`).
- **Error al guardar**.

## Decisiones

- El `include` va **dentro** del `loop` y sin `opt`; el `extend` va en un `opt` aparte. Esa es la diferencia que más se pregunta en estos diagramas.
- La relación `Estudiante "1" -- "0..1" Beca` explica por qué `Beca.buscarVigentePorEstudiante` devuelve una sola beca o `null`.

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
