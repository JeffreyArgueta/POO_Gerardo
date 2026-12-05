# POO115 · 3ª Práctica Evaluada · Ejercicio 2: Implementación de clases (50%)

**Jueves, 23 de octubre de 2026, 13:10 p.m.** · Turno (según archivo): 1310 · Clave Impar

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Implemente el modelo que se presenta.

```mermaid
classDiagram
direction LR
namespace artistas {
class Artista {
    -codigo : String
    -nombreArtistico : String
    -pais : String
}
}
namespace catalogo {
class Album {
    -titulo : String
    -genero : String
    -fechaLanzamiento : LocalDate
    +agregarCancion(isrc : String, titulo : String, duracion : int) boolean
    +imprimirResumen() void
}
class Cancion {
    -isrc : String
    -titulo : String
    -duracion : int
    +valorar(oyente : Oyente, estrellas : int, fecha : LocalDate) boolean
    +calcularPromedio() double
}
class Valoracion {
    -estrellas : int
    -fecha : LocalDate
    +Valoracion(cancion : Cancion, oyente : Oyente, estrellas : int, fecha : LocalDate)
}
}
namespace oyentes {
class Oyente {
    -usuario : String
    -nombre : String
    -suscripcion : Suscripcion
}
class Suscripcion {
    <<enumeration>>
    GRATUITA
    ESTANDAR
    PREMIUM
}
}
class RitmoUES {
    +main(args : String[])$ void
}
Artista "1" -- "0..*" Album
Album "1" *-- "0..6" Cancion
Cancion -- "0..*" Valoracion
Oyente *-- "0..*" Valoracion
Oyente ..> Suscripcion
RitmoUES ..> Artista : usa paquete artistas
RitmoUES ..> Album : usa paquete catalogo
RitmoUES ..> Oyente : usa paquete oyentes
```

El modelo que se presenta permite registrar las valoraciones que los oyentes de una plataforma de música independiente hacen de las canciones de los álbumes publicados por artistas nacionales. Todos los atributos de todas las clases son obligatorios. Debe implementar el modelo validando las multiplicidades. Para las clases en las que no se especifique un constructor en el modelo, identifique e implemente, cuando sea necesario, los constructores requeridos para validar las multiplicidades. Tome en cuenta que sus constructores deben recibir como parámetro únicamente los atributos que se especifican como obligatorios en el modelo y los necesarios para validar las multiplicidades. También debe tener en cuenta que si el oyente tiene suscripción GRATUITA, si las estrellas no están entre 1 y 5 o si la fecha de la valoración es anterior a la fecha de lanzamiento del álbum, la valoración no debe crearse. Todas las clases deben estar encapsuladas. Utilice excepciones para lanzar al método main de la clase RitmoUES los errores de incumplimiento de multiplicidades y precondiciones de las operaciones. El método main debe capturar las excepciones y mostrar los errores. A continuación se detalla la especificación de algunas de las operaciones de la API del modelo.

| Campo | Detalle |
|---|---|
| **Clase** | Album |
| **Operación** | agregarCancion |
| **Breve descripción** | Valida que el álbum tenga menos de 6 canciones.<br>Valida que el código ISRC tenga exactamente 12 caracteres y comience con "SV". Utilice<br>los métodos length y startsWith de la clase String:<br>int caracteres = isrc.length();<br>boolean prefijo = isrc.startsWith("SV");<br>Si se cumplen las validaciones, crea la canción con el código ISRC, el título y la duración<br>(en segundos) recibidos y la agrega a la lista de canciones del álbum. |
| **Precondición** | El álbum tiene menos de 6 canciones. El código ISRC tiene 12 caracteres y comienza<br>con "SV" |
| **Poscondición** | Canción agregada al álbum. Devuelve true si se agregó la canción y false en caso<br>contrario |

| Campo | Detalle |
|---|---|
| **Clase** | Cancion |
| **Operación** | valorar |
| **Breve descripción** | Valida que el oyente no tenga suscripción GRATUITA.<br>Valida que las estrellas estén entre 1 y 5.<br>Valida que la fecha de la valoración no sea anterior a la fecha de lanzamiento del álbum<br>de la canción. Utilice el método isBefore de la clase LocalDate:<br>boolean anterior = fecha.isBefore(album.getFechaLanzamiento());<br>Si se cumplen las validaciones, crea la valoración y la registra en la canción y en el<br>oyente. |
| **Precondición** | El oyente no tiene suscripción GRATUITA. Las estrellas están entre 1 y 5. La fecha de la<br>valoración no es anterior al lanzamiento del álbum |
| **Poscondición** | Valoración registrada en la canción y en el oyente. Devuelve true si se realizó la<br>valoración y false en caso contrario |

| Campo | Detalle |
|---|---|
| **Clase** | Cancion |
| **Operación** | calcularPromedio |
| **Breve descripción** | Calcula el promedio de estrellas de las valoraciones de la canción.<br>Si la canción no tiene valoraciones, devuelve 0. |
| **Precondición** | No hay |
| **Poscondición** | Devuelve el promedio de estrellas |

| Campo | Detalle |
|---|---|
| **Clase** | Album |
| **Operación** | imprimirResumen |
| **Breve descripción** | Muestra el título del álbum y el nombre artístico del artista.<br>Por cada canción muestra: título, duración en formato minutos:segundos, cantidad de<br>valoraciones y promedio de estrellas.<br>Al final muestra la duración total del álbum en formato minutos:segundos. Para dar<br>formato a la duración utilice el método format de la clase String:<br>String texto = String.format("%d:%02d", 215 / 60, 215 % 60); //3:35 |
| **Precondición** | No hay |
| **Poscondición** | Datos requeridos mostrados en pantalla |
