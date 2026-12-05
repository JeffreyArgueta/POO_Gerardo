# POO115 · 3ª Práctica Evaluada · Ejercicio 1: Diseño de clases (50%)

**Jueves, 23 de octubre de 2026, 9:50 a.m.** · Turno (según archivo): 0950 · Clave Impar

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Para el problema que se le presenta, elabore el Diagrama de secuencia del caso de uso Registrar Consulta, encontrando las operaciones (métodos) de las clases del modelo y de las clases controladoras.

```mermaid
flowchart LR
actor["«actor»<br>Veterinario"]
a(["Registrar Consulta"])
b(["Consultar Historial"])
actor --- a
b -. "«extend»" .-> a
```

Al momento de registrar una consulta veterinaria, el usuario deberá ingresar el código de la mascota. El sistema validará el código y, si es válido, mostrará los datos de la mascota encontrada. Si la mascota no se encuentra registrada notificará que no se encontró información. El veterinario ingresará los datos de a consulta y solicitará al sistema que guarde la consulta. El sistema procesará el registro de la nueva consulta, guardará la información y confirmará la acción al usuario Las clases del modelo tendrán la responsabilidad de almacenar y consultar los datos correspondientes. Todas las operaciones de consulta serán estáticas, por lo que no requieren crear objetos para su ejecución. Las operaciones de almacenamiento sí requieren la creación de objetos para su ejecución. Dado que el usuario debe haber iniciado sesión para realizar el caso de uso, asuma que no es necesario recuperar el objeto del veterinario que está realizando la acción. Modele los flujos alternativos que sean necesarios.

```mermaid
classDiagram
direction LR
class Propietario {
    -idPropietario : int
    -nombre : String
    -dui : String
    -telefono : String
    -direccion : String
    -correo : String
}
class Mascota {
    -idMascota : int
    -nombre : String
    -especie : String
    -raza : String
    -fechaNacimiento : Date
    -genero : String
    -pesoActual : double
    -fechaRegistro : Date
}
class Antecedente {
    -idAntecedente : int
    -fechaCreacion : Date
    -antecedentes : String
    -alergias : String
    -observacionesGenerales : String
}
class ConsultaVeterinaria {
    -idConsulta : int
    -fechaHora : DateTime
    -motivo : String
    -sintomas : String
    -diagnostico : String
    -tratamiento : String
    -observaciones : String
}
class TipoConsulta {
    -nombre : String
}
class Cita {
    -idCita : int
    -fechaHora : DateTime
    -estado : String
    -motivo : String
}
class Veterinario {
    <<actor>>
    -idVeterinario : int
    -nombre : String
    -numeroLicencia : String
    -telefono : String
}
class Usuario {
    -nombreUsuario : String
    -clave : String
}
Propietario "1" -- "0..*" Mascota
Mascota -- Antecedente
Mascota "1" -- "0..*" ConsultaVeterinaria
Mascota -- "0..*" Cita
TipoConsulta -- "0..*" ConsultaVeterinaria
ConsultaVeterinaria "0..1" -- "1" Cita
ConsultaVeterinaria "0..*" -- Usuario : veterinario
Veterinario -- Usuario
```
