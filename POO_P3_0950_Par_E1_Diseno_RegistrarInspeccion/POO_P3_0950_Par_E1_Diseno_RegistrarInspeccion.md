# POO115 · 3ª Práctica Evaluada · Ejercicio 1: Diseño de clases (50%)

**Jueves, 23 de octubre de 2026, 9:50 a.m.** · Turno (según archivo): 0950 · Clave Par

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Para el problema que se le presenta, elabore el Diagrama de secuencia del caso de uso Registrar inspección, encontrando las operaciones (métodos) de las clases del modelo y de las clases controladoras.

```mermaid
flowchart LR
actor["«actor»<br>Inspector Calidad"]
a(["Registrar Inspección"])
b(["Registrar Prueba de Resistencia"])
actor --- a
b -. "«extend»" .-> a
```

Al momento de registrar una inspección de calidad, el usuario deberá ingresar el código del lote de producción. El sistema validará el código y, si es válido, mostrará los datos del lote encontrado (tipo de escoba, cantidad de unidades, fecha de fabricación y material). Si el lote no se encuentra registrado, notificará que no se encontró información. Se debe indicar si el lote pasa por control de rutina o revisión por defectos. Si se elige una revisión por defectos se registra una prueba de resistencia. El inspector ingresará los datos de la inspección. El sistema procesará el registro de la nueva inspección, guardará la información y confirmará la acción al usuario. Las clases del modelo tendrán la responsabilidad de almacenar y consultar los datos correspondientes. Todas las operaciones de consulta serán estáticas, por lo que no requieren crear objetos para su ejecución. Las operaciones de almacenamiento sí requieren la creación de objetos para su ejecución. Dado que el usuario debe haber iniciado sesión para realizar el caso de uso, asuma que no es necesario recuperar el objeto del inspector que está realizando la acción. Modele los flujos alternativos que sean necesarios.

```mermaid
classDiagram
direction LR
class Inspector {
    <<actor>>
    -idInspector : int
    -nombre : String
    -carnet : String
    -telefono : String
}
class LoteProduccion {
    -idLote : int
    -codigoLote : String
    -modeloEscoba : String
    -cantidadUnidades : int
    -tipoMaterial : String
    -fechaFabricacion : Date
    -fechaRegistro : Date
}
class Usuario {
    -nombreUsuario : String
    -clave : String
}
class InspeccionCalidad {
    -idInspeccion : int
    -fechaHora : DateTime
    -motivo : String
    -tipoInspeccion : String
    -fallasDetectadas : String
    -causaRaiz : String
    -accionCorrectiva : String
    -observaciones : String
}
class PruebaResistencia {
    -idPrueba : int
    -fechaCreacion : Date
    -defectosDetectados : String
    -observacionesGenerales : String
}
Inspector -- Usuario
LoteProduccion "1" -- "0..*" InspeccionCalidad
Usuario "1" -- "0..*" InspeccionCalidad
InspeccionCalidad -- "0..1" PruebaResistencia
```
