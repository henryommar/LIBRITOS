# LIBRITOS 📚

## Sistema de gestión de biblioteca

**LIBRITOS** es una aplicación de escritorio desarrollada en Java con interfaz gráfica Swing y conexión a una base de datos MySQL. Su objetivo es facilitar la administración de libros, socios, préstamos, devoluciones y reportes de una biblioteca.

## 🎯 Objetivos del proyecto

- Gestionar el catálogo de libros.
- Registrar y administrar socios.
- Gestionar préstamos y devoluciones.
- Validar el acceso de los usuarios.
- Consultar información y generar reportes.
- Aplicar principios de organización de software mediante MVC, DAO y separación de responsabilidades.
- Incorporar pruebas automatizadas y bibliotecas de soporte.

## 🛠️ Tecnologías utilizadas

- **Java:** lenguaje de programación.
- **Java Swing:** interfaz gráfica de escritorio.
- **Apache NetBeans:** entorno de desarrollo.
- **Apache Ant:** compilación y ejecución del proyecto.
- **MySQL:** sistema de gestión de base de datos.
- **JDBC:** conexión entre Java y MySQL.
- **JUnit:** pruebas automatizadas.
- **GitHub:** alojamiento y seguimiento del código fuente.

## 🏗️ Arquitectura del sistema

El proyecto organiza sus componentes para separar la interfaz gráfica, la lógica de negocio y el acceso a datos.

| Paquete | Responsabilidad |
|---|---|
| `controlador` | Coordina las acciones del usuario y la lógica de la aplicación. |
| `modelo` | Contiene las entidades y los servicios de negocio. |
| `dao` | Define el acceso a datos y las implementaciones para MySQL. |
| `vista` | Contiene los componentes y las ventanas de Swing. |
| `mvc` | Organiza el contexto y el punto de entrada de la aplicación. |
| `test` | Contiene las pruebas automatizadas y los objetos falsos utilizados en ellas. |

## 📦 Bibliotecas integradas

El proyecto incorpora las siguientes bibliotecas:

### 1. Apache POI
Permite generar y exportar reportes en formato Excel (`.xlsx`). Se utiliza en el módulo de reportes.

### 2. Logback
Permite registrar eventos de ejecución y errores de la aplicación. La configuración se encuentra en `src/logback.xml`.

### 3. Apache Commons Lang
Proporciona utilidades para trabajar con cadenas de texto. Se utiliza `StringUtils` en las validaciones del servicio de acceso.

### 4. Google Guava
Proporciona utilidades para validar condiciones. Se utiliza `Preconditions` en el modelo `Socio`.

## 🧪 Pruebas automatizadas

El proyecto incluye pruebas para verificar reglas y servicios de negocio, como:

- `ReglasTest`
- `ServicioAccesoTest`
- `ServicioPrestamosTest`
- `ServicioSociosTest`

También incluye implementaciones falsas de DAO para facilitar las pruebas sin depender directamente de la base de datos.

**Último resultado reportado:** 33 pruebas aprobadas en NetBeans. Se recomienda volver a ejecutar todas las pruebas después de los cambios finales para confirmar el resultado de la entrega.

## 🗄️ Base de datos

El archivo `script.sql` contiene el script SQL del proyecto.

Para preparar la base de datos:

1. Instala y ejecuta MySQL.
2. Abre tu cliente de MySQL.
3. Ejecuta el contenido de `script.sql`.
4. Revisa la configuración de conexión en `dao/Conexion.java`.
5. Comprueba que el nombre de la base de datos y las credenciales coincidan con tu entorno local.

No publiques contraseñas reales ni otros datos privados en el repositorio.

## 🚀 Instalación y ejecución

### Requisitos

- Java JDK compatible con el proyecto.
- Apache NetBeans.
- MySQL Server.
- Bibliotecas `.jar` incluidas en la carpeta `lib`.

### Pasos

1. Descarga o clona este repositorio.
2. Abre Apache NetBeans.
3. Selecciona **File → Open Project**.
4. Selecciona la carpeta raíz de `LIBRITOS`.
5. Configura MySQL y ejecuta `script.sql`.
6. Comprueba que las bibliotecas de `lib` estén configuradas en las propiedades del proyecto.
7. Ejecuta una compilación limpia (**Clean and Build**).
8. Ejecuta el proyecto desde NetBeans.

## 📁 Estructura del proyecto

```text
LIBRITOS/
├── lib/                  # Bibliotecas externas
├── nbproject/             # Configuración de NetBeans
├── src/
│   ├── controlador/       # Controladores
│   ├── dao/               # Acceso a datos
│   ├── modelo/            # Entidades y servicios
│   ├── mvc/               # Contexto y clase principal
│   ├── vista/             # Interfaz gráfica
│   └── logback.xml        # Configuración de registros
├── test/
│   ├── fake/              # DAO falsos para pruebas
│   └── modelo/            # Pruebas de servicios y reglas
├── build.xml              # Configuración de Ant
├── script.sql             # Script de base de datos
├── .gitignore             # Archivos excluidos de Git
└── README.md              # Documentación del proyecto
```

## 🔐 Seguridad y buenas prácticas

- Separación de responsabilidades mediante paquetes.
- Validación de datos de entrada en los servicios.
- Uso de DAO para separar la lógica de acceso a datos.
- Registro de errores mediante Logback.
- Pruebas automatizadas de reglas y servicios.
- Exclusión de archivos generados y configuraciones privadas mediante `.gitignore`.

## 📌 Estado del proyecto

Proyecto académico en desarrollo para la gestión de una biblioteca. Incluye módulos de catálogo, socios, préstamos, devoluciones, acceso de usuarios y reportes.

Las funcionalidades y pruebas deben verificarse en el entorno de ejecución antes de la entrega final.

## 👨‍💻 Repositorio

Código fuente alojado en GitHub: [LIBRITOS](https://github.com/henryommar/LIBRITOS)
