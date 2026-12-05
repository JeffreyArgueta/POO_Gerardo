# Solución paso a paso: Diagrama de secuencia — Registrar Inspección

Carpeta: `POO_P3_0950_Par_E1_Diseno_RegistrarInspeccion`.

## 1. Qué se pide

El diagrama de secuencia del caso de uso **Registrar Inspección** (actor: Inspector Calidad). «Registrar Prueba de Resistencia» es un `extend`: solo se ejecuta si el lote pasa por **revisión por defectos**.

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `Inspector Calidad` | actor | ejecuta el caso de uso |
| `FrmRegistrarInspeccion` | interfaz | datos y mensajes |
| `ControladorInspeccion` | controlador | coordina y valida |
| `LoteProduccion` | modelo | se busca por código (estático) |
| `InspeccionCalidad` | modelo | se crea y se guarda |
| `PruebaResistencia` | modelo | se crea solo en revisión por defectos |

El inspector ya inició sesión, así que no se recupera (lo dice el enunciado).

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Insp as Inspector Calidad
    participant Pant as FrmRegistrarInspeccion
    participant Ctrl as ControladorInspeccion
    participant Lote as LoteProduccion
    participant Inspeccion as InspeccionCalidad
    participant Prueba as PruebaResistencia

    Insp->>Pant: ingresarCodigoLote(codigoLote)
    Pant->>Ctrl: buscarLote(codigoLote)
    Ctrl->>Ctrl: validarCodigo(codigoLote)
    alt codigo invalido
        Ctrl-->>Pant: mensaje de codigo invalido
        Pant-->>Insp: mostrarMensaje("Codigo invalido")
    else codigo valido
        Ctrl->>Lote: static buscarPorCodigo(codigoLote)
        Lote-->>Ctrl: lote (o null)
        alt lote no registrado
            Ctrl-->>Pant: null
            Pant-->>Insp: mostrarMensaje("No se encontro informacion")
        else lote encontrado
            Ctrl-->>Pant: lote
            Pant-->>Insp: mostrarDatosLote(modeloEscoba, cantidadUnidades, fechaFabricacion, tipoMaterial)
            Insp->>Pant: seleccionarTipoInspeccion(rutina o revision por defectos)
            Insp->>Pant: ingresarDatosInspeccion(motivo, fallasDetectadas, causaRaiz, accionCorrectiva, observaciones)
            opt tipo = revision por defectos (extend: Registrar Prueba de Resistencia)
                Insp->>Pant: ingresarDatosPrueba(defectosDetectados, observacionesGenerales)
            end
            Insp->>Pant: guardar()
            Pant->>Ctrl: guardarInspeccion(idLote, tipoInspeccion, motivo, fallas, causaRaiz, accionCorrectiva, observaciones)
            Ctrl->>Lote: static buscarPorCodigo(codigoLote)
            Lote-->>Ctrl: lote
            Ctrl->>Inspeccion: new InspeccionCalidad(lote, tipoInspeccion, motivo, fallas, causaRaiz, accionCorrectiva, observaciones)
            opt tipo = revision por defectos
                Pant->>Ctrl: agregarPruebaResistencia(defectosDetectados, observacionesGenerales)
                Ctrl->>Prueba: new PruebaResistencia(inspeccion, defectosDetectados, observacionesGenerales)
                Ctrl->>Inspeccion: setPrueba(prueba)
            end
            Ctrl->>Inspeccion: guardar()
            alt error al guardar
                Inspeccion-->>Ctrl: excepcion
                Ctrl-->>Pant: mensaje de error
                Pant-->>Insp: mostrarMensaje("No se pudo guardar la inspeccion")
            else guardado correcto
                Inspeccion-->>Ctrl: idInspeccion
                Ctrl-->>Pant: confirmacion
                Pant-->>Insp: mostrarMensaje("Inspeccion registrada correctamente")
            end
        end
    end
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorInspeccion` | `buscarLote(codigoLote)` | instancia | valida y busca el lote |
| `ControladorInspeccion` | `validarCodigo(codigoLote)` | instancia (privada) | valida el formato |
| `ControladorInspeccion` | `guardarInspeccion(...)` | instancia | crea y guarda la inspección |
| `ControladorInspeccion` | `agregarPruebaResistencia(defectos, observaciones)` | instancia | crea la prueba y la enlaza a la inspección |
| `LoteProduccion` | `buscarPorCodigo(codigoLote)` | **static** | devuelve el lote o `null` |
| `InspeccionCalidad` | `new InspeccionCalidad(lote, tipo, motivo, fallas, causaRaiz, accion, observaciones)` | instancia | crea la inspección enlazada al lote |
| `InspeccionCalidad` | `setPrueba(prueba)` | instancia | multiplicidad `0..1` hacia `PruebaResistencia` |
| `InspeccionCalidad` | `guardar()` | instancia | almacena la inspección (y su prueba) |
| `PruebaResistencia` | `new PruebaResistencia(inspeccion, defectos, observaciones)` | instancia | crea la prueba |

## Flujos alternativos modelados

- **Código inválido** y **lote no registrado** ("No se encontró información").
- **Rutina vs. revisión por defectos**: el `opt` aparece dos veces: primero para capturar los datos de la prueba y luego para crearla. Si es rutina, ninguno se ejecuta.
- **Error al guardar**.

## Decisiones

- La relación `InspeccionCalidad -- 0..1 PruebaResistencia` explica por qué la prueba es opcional y se crea después de la inspección.
- Se consulta el lote con una operación estática (no existe aún ningún objeto que llamar).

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
