# Solución paso a paso: Diagrama de secuencia — Registrar Consulta

Carpeta: `POO_P3_0950_Impar_E1_Diseno_RegistrarConsulta`.

## 1. Qué se pide

El diagrama de secuencia del caso de uso **Registrar Consulta** (actor: Veterinario), con las operaciones de las clases del **modelo** y del **controlador**. «Consultar Historial» es un `extend`: ocurre solo si el veterinario lo pide.

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `Veterinario` | actor | quien ejecuta el caso de uso |
| `FrmRegistrarConsulta` | interfaz (pantalla) | recibe datos y muestra mensajes |
| `ControladorConsulta` | controlador | coordina el flujo y valida |
| `Mascota` | modelo | se busca por código (consulta estática) |
| `TipoConsulta` | modelo | se lista y se busca para clasificar la consulta |
| `ConsultaVeterinaria` | modelo | se crea y se guarda (almacenamiento) |

No aparece el objeto `Veterinario`/`Usuario`: el enunciado dice que, como ya inició sesión, **no hace falta recuperarlo**. `Cita`, `Antecedente` y `Propietario` no intervienen en este flujo.

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Vet as Veterinario
    participant Pant as FrmRegistrarConsulta
    participant Ctrl as ControladorConsulta
    participant Mascota as Mascota
    participant Tipo as TipoConsulta
    participant Consulta as ConsultaVeterinaria

    Vet->>Pant: ingresarCodigoMascota(codigo)
    Pant->>Ctrl: buscarMascota(codigo)
    Ctrl->>Ctrl: validarCodigo(codigo)
    alt codigo invalido
        Ctrl-->>Pant: mensaje de codigo invalido
        Pant-->>Vet: mostrarMensaje("Codigo invalido")
    else codigo valido
        Ctrl->>Mascota: static buscarPorId(idMascota)
        Mascota-->>Ctrl: mascota (o null)
        alt mascota no registrada
            Ctrl-->>Pant: null
            Pant-->>Vet: mostrarMensaje("No se encontro informacion")
        else mascota encontrada
            Ctrl-->>Pant: mascota
            Pant-->>Vet: mostrarDatosMascota(nombre, especie, raza, genero, pesoActual)
            opt consultar historial (extend)
                Vet->>Pant: solicitarHistorial()
                Pant->>Ctrl: consultarHistorial(idMascota)
                Ctrl->>Consulta: static buscarPorMascota(idMascota)
                Consulta-->>Ctrl: lista de consultas
                Ctrl-->>Pant: lista de consultas
                Pant-->>Vet: mostrarHistorial(consultas)
            end
            Pant->>Ctrl: obtenerTiposConsulta()
            Ctrl->>Tipo: static obtenerTodos()
            Tipo-->>Ctrl: lista de tipos
            Ctrl-->>Pant: lista de tipos
            Vet->>Pant: ingresarDatosConsulta(tipo, motivo, sintomas, diagnostico, tratamiento, observaciones)
            Vet->>Pant: guardar()
            Pant->>Ctrl: guardarConsulta(idMascota, idTipo, motivo, sintomas, diagnostico, tratamiento, observaciones)
            Ctrl->>Tipo: static buscarPorId(idTipo)
            Tipo-->>Ctrl: tipoConsulta
            Ctrl->>Consulta: new ConsultaVeterinaria(mascota, tipoConsulta, motivo, sintomas, diagnostico, tratamiento, observaciones)
            Ctrl->>Consulta: guardar()
            alt error al guardar
                Consulta-->>Ctrl: excepcion
                Ctrl-->>Pant: mensaje de error
                Pant-->>Vet: mostrarMensaje("No se pudo guardar la consulta")
            else guardado correcto
                Consulta-->>Ctrl: idConsulta
                Ctrl-->>Pant: confirmacion
                Pant-->>Vet: mostrarMensaje("Consulta registrada correctamente")
            end
        end
    end
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorConsulta` | `buscarMascota(codigo)` | instancia | valida el código y pide la mascota al modelo |
| `ControladorConsulta` | `validarCodigo(codigo)` | instancia (privada) | comprueba que el código tenga un formato válido |
| `ControladorConsulta` | `obtenerTiposConsulta()` | instancia | entrega los tipos para elegir |
| `ControladorConsulta` | `consultarHistorial(idMascota)` | instancia | flujo del `extend` |
| `ControladorConsulta` | `guardarConsulta(...)` | instancia | arma y guarda la consulta |
| `Mascota` | `buscarPorId(idMascota)` | **static** | devuelve la mascota o `null` |
| `TipoConsulta` | `obtenerTodos()`, `buscarPorId(id)` | **static** | consultas |
| `ConsultaVeterinaria` | `buscarPorMascota(idMascota)` | **static** | historial de la mascota |
| `ConsultaVeterinaria` | constructor `new ConsultaVeterinaria(mascota, tipo, motivo, ...)` | instancia | crea el objeto con sus relaciones (`Mascota`, `TipoConsulta`) |
| `ConsultaVeterinaria` | `guardar()` | instancia | almacena la consulta |

## Flujos alternativos modelados

- **Código inválido**: el controlador lo rechaza antes de ir al modelo.
- **Mascota no registrada**: `buscarPorId` devuelve `null` y se muestra "No se encontró información".
- **Consultar historial** (`opt`, el `extend`): solo si el veterinario lo solicita.
- **Error al guardar**: se informa al usuario en lugar de confirmar.

## Decisiones

- La búsqueda es `static` y el guardado requiere un `new`, como pide el enunciado ("las operaciones de consulta serán estáticas… las de almacenamiento requieren crear objetos").
- La pantalla nunca llama al modelo: siempre pasa por el controlador.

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
