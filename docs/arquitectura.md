## 9. Flujo general del sistema

El siguiente diagrama representa el flujo de funcionamiento de LIBRITOS, desde el inicio de sesión hasta las operaciones disponibles en el sistema.

```mermaid
flowchart TD
    A([Inicio de la aplicación]) --> B[Mostrar pantalla de inicio de sesión]
    B --> C[Ingresar usuario y contraseña]
    C --> D{¿Credenciales válidas?}
    D -- No --> E[Mostrar mensaje de error]
    E --> B
    D -- Sí --> F[Mostrar ventana principal]

    F --> G{Seleccionar módulo}
    G --> H[Gestión de libros]
    G --> I[Gestión de socios]
    G --> J[Préstamos y devoluciones]
    G --> K[Reportes]

    H --> L[Controlador]
    I --> L
    J --> L
    K --> L

    L --> M[Modelo y servicios]
    M --> N[DAO]
    N --> O[(Base de datos MySQL)]
    O --> P[Devolver resultado]
    P --> Q[Actualizar la interfaz]

    Q --> G
    G --> R([Cerrar aplicación])
```

## 10. Flujo de comunicación entre capas

La aplicación organiza las operaciones de la siguiente manera:

1. **Vista:** muestra formularios, botones, tablas y resultados al usuario.
2. **Controlador:** recibe las acciones realizadas en la interfaz.
3. **Modelo y servicios:** ejecutan las validaciones y las reglas del negocio.
4. **DAO:** realiza las operaciones de consulta, registro, actualización o eliminación de datos.
5. **MySQL:** almacena y proporciona la información solicitada.
6. **Respuesta:** el resultado vuelve a las capas correspondientes y se refleja en la interfaz gráfica.

Esta separación ayuda a mantener el código organizado y facilita el mantenimiento y las pruebas automatizadas.
