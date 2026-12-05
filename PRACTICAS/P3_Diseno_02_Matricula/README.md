# PRÁCTICA · Tipo P3 · Ejercicio de Diseño: Registrar matrícula

**Tipo de ejercicio:** `P3 – DISEÑO` · Diagrama de secuencia con clases controladoras y clases del modelo (se parece a *POO_P3_..._E1_Diseno_...*).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta
- Duración sugerida: 35 minutos (en la práctica real, el ejercicio de diseño vale 50% de un examen de 70 minutos)
- Los diagramas UML se realizan en un proyecto de Astah Community (o, para practicar, en Mermaid/papel)

## Enunciado

Para el problema que se le presenta, elabore el Diagrama de secuencia del caso de uso Registrar matrícula, encontrando las operaciones (métodos) de las clases del modelo y de las clases controladoras.

```mermaid
flowchart LR
actor["«actor»<br>Secretaria Académica"]
a(["Registrar matrícula"])
b(["Aplicar beca"])
c(["Consultar grupos"])
actor --- a
b -. "«extend»" .-> a
c -. "«include»" .-> a
```

Al momento de registrar una matrícula, la secretaria digitará el carnet del estudiante. El sistema validará el carnet y, si es válido, mostrará el nombre y la carrera del estudiante encontrado y creará la matrícula con la fecha actual. Si el estudiante no se encuentra registrado, notificará que no se encontró información.

Para inscribir materias, la secretaria consultará los grupos disponibles (caso de uso Consultar grupos) y seleccionará uno. El sistema verificará que el grupo tenga cupo. Si hay cupo, agrega la inscripción a la matrícula y disminuye en 1 el cupo del grupo; si no hay cupo, muestra el mensaje "Grupo sin cupo disponible". Este proceso se repite por cada grupo que se inscriba.

Si el estudiante tiene una beca vigente, la secretaria podrá aplicarla a la matrícula (caso de uso Aplicar beca). El sistema buscará la beca del estudiante y, si existe, registrará el porcentaje de descuento en la matrícula. Al finalizar, la secretaria guardará la matrícula; el sistema calculará el total de la matrícula (suma de los créditos de cada materia inscrita multiplicada por el costo del crédito, menos el descuento de la beca si fue aplicada) y la guardará, confirmando la acción al usuario. Dado que el usuario debe haber iniciado sesión, se puede conocer el empleado que registra la matrícula a través del usuario con sesión. Las clases del modelo tendrán la responsabilidad de almacenar y consultar los datos correspondientes. Todas las operaciones de consulta serán estáticas, por lo que no requieren crear objetos para su ejecución. Las operaciones de almacenamiento sí requieren la creación de objetos para su ejecución. Modele los flujos alternativos que sean necesarios.

```mermaid
classDiagram
direction LR
class Estudiante {
    -carnet : String
    -nombre : String
    -carrera : String
}
class Matricula {
    -numero : String
    -fecha : LocalDate
    -descuento : double
    -total : double
}
class Grupo {
    -codigo : String
    -numero : int
    -cupo : int
    -horario : String
}
class Materia {
    -codigo : String
    -nombre : String
    -creditos : int
}
class Beca {
    -tipo : String
    -porcentajeDescuento : double
    -vigente : boolean
}
class Usuario {
    -nombreUsuario : String
    -clave : String
}
class Empleado {
    -codigo : String
    -nombre : String
}
class Inscripcion {
    -fechaInscripcion : LocalDate
}
Estudiante "1" -- "0..*" Matricula
Estudiante "1" -- "0..1" Beca
Empleado "1" -- "0..*" Matricula
Usuario "0..1" -- "1" Empleado
Materia "1" -- "0..*" Grupo
Matricula "0..*" -- "1..*" Grupo : Inscripcion ▶
Inscripcion .. Matricula : clase asociación con Grupo
```
