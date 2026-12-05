# Solución paso a paso: Diagrama de secuencia — Registrar escuela

Carpeta: `POO_P3_1530_Impar_E1_Diseno_RegistrarEscuela`.

## 1. Qué se pide

El diagrama de secuencia de **Registrar escuela** (actor: Supervisor). «Registrar población» es un `extend`: se continúa en otro caso de uso (ver el ejercicio `POO_P3_1530_Par_E1`).

## 2. Elementos que participan

| Participante | Rol | Por qué |
|---|---|---|
| `Supervisor` | actor | ejecuta el caso de uso |
| `FrmRegistrarEscuela` | interfaz | combos en cascada y mensajes |
| `ControladorEscuela` | controlador | coordina el flujo |
| `Departamento`, `Municipio`, `Distrito` | modelo | catálogos que se consultan de forma estática |
| `Escuela` | modelo | se crea con su distrito y se guarda |

## 3. La idea clave: listas en cascada

El enunciado describe tres filtros encadenados, que salen del modelo `Departamento -- 1..* Municipio -- 1..* Distrito`:

1. Se cargan los **departamentos**.
2. Al elegir uno, se filtran sus **municipios**.
3. Al elegir un municipio, se filtran sus **distritos**.

Cada paso es una consulta **estática** con el código del nivel anterior como parámetro (`buscarPorDepartamento`, `buscarPorMunicipio`). La `Escuela` solo se relaciona con el distrito (`Escuela "0..*" -- Distrito`); municipio y departamento se deducen de él.

## Diagrama de secuencia

Archivo fuente: `diagrama_secuencia.mmd` (Mermaid). El mismo código está aquí para verlo directamente en un visor de Markdown con soporte Mermaid.

```mermaid
sequenceDiagram
    autonumber
    actor Sup as Supervisor
    participant Pant as FrmRegistrarEscuela
    participant Ctrl as ControladorEscuela
    participant Depto as Departamento
    participant Muni as Municipio
    participant Dist as Distrito
    participant Escuela as Escuela

    Sup->>Pant: abrirRegistroEscuela()
    Pant->>Ctrl: obtenerDepartamentos()
    Ctrl->>Depto: static obtenerTodos()
    Depto-->>Ctrl: lista de departamentos
    Ctrl-->>Pant: lista de departamentos
    Pant-->>Sup: mostrarDepartamentos(nombres)
    Sup->>Pant: seleccionarDepartamento(codigoDepartamento)
    Pant->>Ctrl: obtenerMunicipios(codigoDepartamento)
    Ctrl->>Muni: static buscarPorDepartamento(codigoDepartamento)
    Muni-->>Ctrl: lista de municipios
    alt departamento sin municipios
        Ctrl-->>Pant: lista vacia
        Pant-->>Sup: mostrarMensaje("No hay municipios para el departamento")
    else hay municipios
        Ctrl-->>Pant: lista de municipios
        Pant-->>Sup: mostrarMunicipios(nombres)
        Sup->>Pant: seleccionarMunicipio(codigoMunicipio)
        Pant->>Ctrl: obtenerDistritos(codigoMunicipio)
        Ctrl->>Dist: static buscarPorMunicipio(codigoMunicipio)
        Dist-->>Ctrl: lista de distritos
        alt municipio sin distritos
            Ctrl-->>Pant: lista vacia
            Pant-->>Sup: mostrarMensaje("No hay distritos para el municipio")
        else hay distritos
            Ctrl-->>Pant: lista de distritos
            Pant-->>Sup: mostrarDistritos(nombres)
            Sup->>Pant: seleccionarDistrito(codigoDistrito)
            Sup->>Pant: ingresarDatosEscuela(codigo, nombre, direccion)
            Sup->>Pant: guardar()
            Pant->>Ctrl: guardarEscuela(codigo, nombre, direccion, codigoDistrito)
            Ctrl->>Escuela: static existeCodigo(codigo)
            Escuela-->>Ctrl: boolean
            alt codigo de escuela ya registrado
                Ctrl-->>Pant: mensaje de error
                Pant-->>Sup: mostrarMensaje("La escuela ya esta registrada")
            else codigo disponible
                Ctrl->>Dist: static buscarPorCodigo(codigoDistrito)
                Dist-->>Ctrl: distrito
                Ctrl->>Escuela: new Escuela(codigo, nombre, direccion, distrito)
                Ctrl->>Escuela: guardar()
                alt error al guardar
                    Escuela-->>Ctrl: excepcion
                    Ctrl-->>Pant: mensaje de error
                    Pant-->>Sup: mostrarMensaje("No se pudo guardar la escuela")
                else guardado correcto
                    Escuela-->>Ctrl: confirmacion
                    Ctrl-->>Pant: confirmacion
                    Pant-->>Sup: mostrarMensaje("Escuela registrada correctamente")
                    opt registrar poblacion (extend)
                        Sup->>Pant: solicitarRegistrarPoblacion()
                        Note over Sup,Escuela: Continua en el caso de uso Registrar poblacion
                    end
                end
            end
        end
    end
```

## Operaciones encontradas

| Clase | Operación | Tipo | Qué hace |
|---|---|---|---|
| `ControladorEscuela` | `obtenerDepartamentos()` | instancia | lista para el primer combo |
| `ControladorEscuela` | `obtenerMunicipios(codigoDepartamento)` | instancia | filtra por departamento |
| `ControladorEscuela` | `obtenerDistritos(codigoMunicipio)` | instancia | filtra por municipio |
| `ControladorEscuela` | `guardarEscuela(codigo, nombre, direccion, codigoDistrito)` | instancia | valida y guarda |
| `Departamento` | `obtenerTodos()` | **static** | todos los departamentos |
| `Municipio` | `buscarPorDepartamento(codigoDepartamento)` | **static** | municipios del departamento |
| `Distrito` | `buscarPorMunicipio(codigoMunicipio)`, `buscarPorCodigo(codigo)` | **static** | distritos del municipio / uno por código |
| `Escuela` | `existeCodigo(codigo)` | **static** | evita códigos duplicados |
| `Escuela` | `new Escuela(codigo, nombre, direccion, distrito)` | instancia | crea la escuela enlazada al distrito |
| `Escuela` | `guardar()` | instancia | almacena la escuela |

## Flujos alternativos modelados

- **Departamento sin municipios** y **municipio sin distritos**: se avisa y no se continúa.
- **Código de escuela ya registrado**.
- **Error al guardar**.
- **Registrar población** (`opt`, el `extend`): al terminar de guardar, el supervisor puede continuar con ese caso de uso.

## Decisiones

- Las consultas devuelven listas; si están vacías, el controlador decide qué mensaje mostrar (la pantalla solo lo presenta).
- La verificación de código duplicado (`Escuela.existeCodigo`) es una suposición propia: es un flujo alternativo típico al guardar. Si tu profesor no lo pide, puedes quitar ese `alt`.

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
