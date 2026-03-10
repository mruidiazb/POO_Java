# POO_Java: Guía Detallada de Conceptos

Este proyecto sirve como una base educativa para comprender los pilares de la Programación Orientada a Objetos (POO) en Java.

## Conceptos de POO Implementados

### 1. Clases y Objetos
*   **Clase**: Es la plantilla o molde (ej: `Estudiante`, `Asignatura`).
*   **Objeto**: Es la instancia física de una clase creada con la palabra clave `new` en el `main`.

### 2. Atributos y Modificadores de Acceso
*   Se utilizan atributos para definir las características del objeto.
*   **Encapsulamiento**: Todos los atributos son `private` para proteger los datos, obligando al uso de métodos `public` para interactuar con ellos.

### 3. Encapsulamiento (Getters y Setters)
*   Uso de métodos `get` para recuperar valores y `set` para modificarlos, permitiendo validaciones internas.

### 4. Métodos (Void y con Retorno)
*   **Métodos Void**: Realizan una acción sin devolver valor (ej: `escribirDatos`, `matricularEnAsignatura`).
*   **Métodos con Retorno (Funciones)**: Devuelven un valor procesado (ej: `obtenerNombreCompleto`).

### 5. Constructores y palabra clave `this`
*   **Constructor por Defecto**: Permite crear objetos con valores iniciales predefinidos.
*   **Constructor Parametrizado**: Permite inicializar objetos con datos específicos desde su creación.
*   **`this`**: Se utiliza para diferenciar los atributos de la clase de los parámetros de los métodos.

### 6. Tipos de Datos Utilizados
*   **Primitivos**: `int` (edad), `long` (id identificación), `double` (notas), `boolean` (estado activo/obligatorio).
*   **Objetos/Wrappers**: `String` (textos), `UUID` (identificadores únicos universales), `Object` (materiales genéricos).
*   **API de Tiempo (java.time)**: `LocalDate` (fechas) y `LocalDateTime` (fechas con hora).

### 7. Entrada y Salida de Datos (I/O)
*   **Clase Scanner**: Se utiliza para leer la entrada del usuario desde la consola.
*   **Escritura**: Uso de `System.out.println` organizado dentro de los propios objetos para mostrar su estado.

## Estructura de Paquetes
*   `dominio`: Contiene las entidades lógicas del negocio.
*   `execution`: Contiene la clase `Principal` que actua como punto de entrada de la aplicación.

---

## Cómo Ejecutar
Compila todos los archivos y ejecuta la clase `execution.Principal`. El programa te guiará a través de la creación de un estudiante y una asignatura aplicando todos los conceptos anteriores.
