# Arquitectura del sistema LIBRITOS

## 1. Descripción general

LIBRITOS es una aplicación de escritorio desarrollada en Java Swing para gestionar libros, socios, préstamos, devoluciones y reportes de una biblioteca.

El sistema utiliza una arquitectura basada en el patrón **Modelo-Vista-Controlador (MVC)** y el patrón **DAO** para separar la interfaz gráfica, la lógica de negocio y el acceso a la base de datos.

## 2. Diagrama de arquitectura

```mermaid
flowchart TD
    V[Vista - Swing] --> C[Controladores]
    C --> M[Modelo y servicios]
    M --> D[DAO]
    D --> DB[(Base de datos MySQL)]
```

## 3. Organización de paquetes

### `vista`

Contiene las ventanas, paneles y componentes gráficos de la aplicación. Presenta información al usuario y permite interactuar con las funcionalidades del sistema.

### `controlador`

Recibe las acciones del usuario desde la interfaz y coordina las operaciones correspondientes mediante los servicios y componentes del modelo.

### `modelo`

Contiene las entidades y los servicios que implementan las reglas y operaciones del negocio.

### `dao`

Define las operaciones de acceso a datos e incluye las implementaciones que interactúan con MySQL mediante JDBC.

### `mvc`

Contiene componentes de organización general, como el contexto de la aplicación y la clase principal de ejecución.

### `test`

Contiene las pruebas automatizadas de las reglas y servicios, además de implementaciones falsas de DAO para facilitar las pruebas.

## 4. Patrones de diseño

- **MVC:** separa la interfaz gráfica, el control de las acciones y los datos o servicios del sistema.
- **DAO:** centraliza el acceso a la base de datos y evita mezclar las consultas SQL con la interfaz gráfica.
- **Inyección de dependencias:** permite proporcionar dependencias a los servicios y facilita la sustitución de implementaciones durante las pruebas.

## 5. Persistencia de datos

La aplicación utiliza MySQL como sistema de gestión de base de datos y JDBC para establecer la conexión y ejecutar operaciones de persistencia.

El archivo `script.sql` contiene el script SQL utilizado para preparar la base de datos del proyecto.

## 6. Bibliotecas de soporte

- **Apache POI:** generación de reportes Excel.
- **Logback:** registro de eventos y errores.
- **Apache Commons Lang:** utilidades para validación y manejo de cadenas.
- **Google Guava:** validación de condiciones mediante utilidades como `Preconditions`.

## 7. Pruebas

Las pruebas automatizadas verifican reglas y servicios del sistema. Los DAO falsos permiten comprobar parte de la lógica sin depender directamente de una conexión real a MySQL.

## 8. Objetivo de la arquitectura

La organización busca facilitar el mantenimiento, las pruebas y la ampliación del sistema, manteniendo separadas las responsabilidades de la interfaz, la lógica de negocio y el acceso a datos.
