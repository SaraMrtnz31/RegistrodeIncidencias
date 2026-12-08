# Registro de Incidencias

## Descripción del proyecto

Registro de Incidencias es una aplicación móvil desarrollada en Kotlin utilizando Android Studio y Jetpack Compose.

Su objetivo es permitir que el usuario registre incidencias mediante un formulario, agregue una descripción, seleccione un nivel de prioridad y consulte los registros guardados.

La aplicación utiliza Room para almacenar la información en una base de datos local basada en SQLite, permitiendo conservar las incidencias incluso después de cerrar y volver a abrir la aplicación.

## Funcionalidades principales

- **Registro de incidencias:** permite ingresar el título y la descripción de una incidencia.
- **Selección de prioridad:** ofrece tres opciones: Baja, Media y Alta.
- **Validación de campos:** evita registrar incidencias cuando el título o la descripción están vacíos.
- **Consulta de registros:** muestra las incidencias que han sido guardadas.
- **Persistencia de datos:** almacena las incidencias mediante Room para conservar la información al cerrar la aplicación.
- **Acelerómetro:** permite visualizar los valores de los ejes X, Y y Z del sensor cuando está disponible en el dispositivo.

## Tecnologías utilizadas

- Kotlin: lenguaje de programación.
- Android Studio: entorno de desarrollo.
- Jetpack Compose: construcción de la interfaz de usuario.
- ViewModel: manejo de los datos y estados de la aplicación.
- Room: persistencia de datos.
- SQLite: base de datos local.
- Kotlin Coroutines y Flow: ejecución de operaciones y observación de los registros.

## Estructura del proyecto

La aplicación utiliza una estructura organizada para separar las responsabilidades de sus componentes.

### Paquete data

Contiene los archivos relacionados con el almacenamiento de información:

- `Incidencia.kt`: entidad que representa la tabla de incidencias.
- `IncidenciaDao.kt`: contiene las operaciones para insertar y consultar registros.
- `IncidenciaRepository.kt`: conecta las operaciones del DAO con el ViewModel.
- `AppDatabase.kt`: administra la base de datos local mediante Room.

### Paquete viewmodel

Contiene los archivos encargados del manejo de los datos:

- `IncidenciaViewModel.kt`: administra los estados y las operaciones de la aplicación.
- `IncidenciaViewModelFactory.kt`: permite crear el ViewModel con sus dependencias.

### Interfaz de usuario

- `MainActivity.kt`: contiene la actividad principal y la interfaz desarrollada con Jetpack Compose.

## Modelo de datos

La aplicación utiliza una entidad llamada `Incidencia`, almacenada en una tabla denominada `incidencias`.

Los campos son:

| Campo | Descripción |
|---|---|
| id | Identificador generado automáticamente. |
| titulo | Título de la incidencia. |
| descripcion | Descripción del problema registrado. |
| prioridad | Nivel de prioridad seleccionado. |

## Funcionamiento de la persistencia

Cuando el usuario registra una incidencia, el ViewModel envía la información al Repository. Este utiliza el DAO para insertar el registro en la base de datos administrada por Room.

Para consultar las incidencias, el DAO realiza una consulta que devuelve los registros almacenados. El ViewModel observa estos datos y la interfaz se actualiza para mostrar la información.

Se realizaron pruebas de persistencia comprobando que las incidencias continúan disponibles después de cerrar y volver a abrir la aplicación.

## Instrucciones para ejecutar el proyecto

1. Descargar o clonar el repositorio desde GitHub.
2. Abrir el proyecto en Android Studio.
3. Esperar a que finalice la sincronización de Gradle.
4. Ejecutar la aplicación en un emulador o dispositivo Android compatible.
5. Ingresar los datos de una incidencia y presionar el botón Crear Reporte.
6. Consultar el registro en la lista de incidencias.

## Limitaciones y mejoras futuras

Actualmente, la aplicación permite registrar y consultar incidencias, pero todavía no dispone de opciones para editar o eliminar registros.

Como mejoras futuras se plantea incorporar estas operaciones, agregar filtros por prioridad y considerar un sistema de almacenamiento remoto.

## Autor

**Nombre:** Sara Portillo 2924042022

**Proyecto académico:** Registro de Incidencias

**Asignatura:** Técnicas de Producción Industrial de Software I

**Ciclo:** 02-2026