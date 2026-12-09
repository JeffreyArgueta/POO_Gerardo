# Ejercicios de práctica (estilo P3 y P4)

Ejercicios nuevos, inventados a partir de la estructura de `POO_P3_*` y `POO_P4_*`. Cada carpeta tiene su `README.md` con el enunciado. En la rama `main` solo están los enunciados; en la rama `soluciones-practicas` cada carpeta incluye además `SOLUCION.md` (explicación paso a paso y comandos) y el proyecto Maven resuelto (o `diagrama_secuencia.mmd` en los de diseño). Resuélvelos tú primero y compara.

## Cómo saber qué tipo de ejercicio es

El nombre de la carpeta empieza con el tipo (`P3_` o `P4_`) y el segundo bloque indica si es de diseño o implementación. Además, cada `README.md` empieza con una línea **Tipo de ejercicio**.

| | **P3 – DISEÑO** | **P3 – IMPLEMENTACIÓN** | **P4 – IMPLEMENTACIÓN** |
|---|---|---|---|
| Se parece a | `POO_P3_*_E1_Diseno_*` | `POO_P3_*_E2_Implementacion_*` | `POO_P4_*_E1_Implementacion_*` |
| Qué se pide | Diagrama de secuencia de un caso de uso (clases controladoras y del modelo) | Implementar un modelo UML validando multiplicidades | Implementar un modelo con herencia, abstracción e interfaces |
| Entrega | Diagrama (Astah / Mermaid / papel) | Proyecto Maven con paquetes, `main` y excepciones | Proyecto Maven (un paquete), `main` y excepciones |
| Conceptos clave | `static` para consultas, `new` para guardar, `alt`/`loop`/`opt`, clase asociación | Constructores con obligatorios, enum anidado, `«obligatorio»`, `length`/`startsWith`, fechas, `boolean` | `abstract`, `interface`, `super.toString()`, constantes, polimorfismo, `IllegalArgumentException` |
| Salida esperada | No aplica | No (se prueba en el `main`) | **Sí**, texto exacto en el enunciado |

## Índice

### Tipo P3
| Carpeta | Tipo | Tema |
|---|---|---|
| `P3_Diseno_01_ReservaCancha` | Diseño | Registrar reserva de cancha (con detalle y extend) |
| `P3_Diseno_02_Matricula` | Diseño | Registrar matrícula (include, extend y cupo) |
| `P3_Implementacion_01_IdiomasUES` | Implementación | Academia de idiomas (cupo, estudiante activo, enum anidado) |
| `P3_Implementacion_02_HotelUES` | Implementación | Hotel (máximo de habitaciones, traslape de fechas, descuentos) |

### Tipo P4
| Carpeta | Subtipo | Tema |
|---|---|---|
| `P4_Implementacion_01_SalonBelleza` | Abstracta + clase intermedia | Citas de un salón (como Veterinaria) |
| `P4_Implementacion_02_Gimnasio` | Abstracta + clase intermedia | Sesiones de rutinas (como Evaluaciones) |
| `P4_Implementacion_03_Tienda` | Interfaz + contenedor | Carrito de compras (como Proyectos) |
| `P4_Implementacion_04_Viajes` | Interfaz + contenedor | Itinerario de boletos (como Restaurante) |
| `P4_Implementacion_05_Biblioteca` | Interfaz + contenedor | Materiales de un usuario (como Restaurante) |
| `P4_Implementacion_06_Taller` | Abstracta + clase intermedia | Intervenciones de un vehículo (como Veterinaria) |

### Tipo P5 (JavaFX + MongoDB)
| Carpeta | Subtipo | Tema |
|---|---|---|
| `P5_Implementacion_01_Productos` | ComboBox de activos | Producto y categoría activa (como Animal), con precio + IVA |
| `P5_Implementacion_02_Citas` | ComboBox de activos | Cita y médico disponible (como Tarea), con `DatePicker` |
| `P5_Implementacion_03_AlquilerVehiculos` | Búsqueda por código | Cliente y vehículo (entidades distintas), disponibilidad y descuento |
| `P5_Implementacion_04_TrasladoBodegas` | Búsqueda por código | Dos bodegas (como Transferencia), validación contra existencias |

Se resuelven sobre el proyecto base `EJEMPLO_P5` (paquete `poo.pe5`). Cada README trae el diagrama, el FXML y el método `initializeCollections`.

## PDF

- `PRACTICAS_P3.pdf`: los 4 ejercicios de tipo P3.
- `PRACTICAS_P4.pdf`: los 4 ejercicios de tipo P4.
- `PRACTICAS_P5.pdf`: los 4 ejercicios de tipo P5.
