Información Académica
Autor: Luis Alejandro Pachon Jimenez
Institución: Universidad de Cundinamarca — Facultad de Ingeniería
Programa: Ingeniería de Sistemas
Docente: Pedro Gustavo Melendez Rivera
Este es el documento técnico del microservicio de gestión de tareas académicas, estructurado para mayor claridad y siguiendo los lineamientos de arquitectura hexagonal y seguridad profesional.

---

Tareas Académicas — API REST con Arquitectura Hexagonal

Microservicio para gestión de tareas académicas desarrollado con Java 21, Spring Boot 4.0.5 y PostgreSQL. Implementa el patrón de puertos y adaptadores y cumple con controles de seguridad OWASP ASVS 4.0.3.

### Descripción del problema
Aplicación diseñada para que un estudiante pueda registrar, consultar, completar y eliminar tareas académicas. El sistema garantiza la organización de actividades pendientes mediante un control estricto de estados y validaciones de negocio ejecutadas directamente desde el dominio.

### Arquitectura Hexagonal

El proyecto se divide en capas para desacoplar la lógica de negocio de la infraestructura tecnológica.



#### Estructura de directorios

**Capa de Dominio (domain)**
* **model/Tarea.java**: Entidad pura del dominio sin dependencias de frameworks.
* **model/gateway/TareaGateway.java**: Puerto de salida que define el contrato de persistencia.
* **usecase/TareaUseCase.java**: Puerto de entrada que contiene la lógica de negocio.

**Capa de Infraestructura (infrastructure)**
* **driver_adapters/jpa_repository**: Contiene la entidad JPA (TareaData), el repositorio Spring Data y la implementación del gateway (TareaDataGatewayImp).
* **mapper/TareaMapper.java**: Componente encargado de la conversión entre el modelo de dominio y la entidad de base de datos.
* **entry_points/TareaController.java**: Adaptador de entrada que expone los recursos mediante una API REST.
* **entry_points/GlobalExceptionHandler.java**: Componente para la gestión centralizada de excepciones.

**Capa de Aplicación (application)**
* **config/UseCaseConfig.java**: Configuración para registrar los casos de uso como beans gestionados por el contenedor de Spring.

---

### Puertos y Adaptadores

| Elemento | Tipo | Descripción |
| :--- | :--- | :--- |
| TareaGateway | Puerto de salida | Interfaz que define las operaciones de persistencia. |
| TareaUseCase | Puerto de entrada | Orquestador de la lógica y validación de reglas. |
| TareaController | Adaptador de entrada | Punto de acceso REST para clientes externos. |
| TareaDataGatewayImp | Adaptador de salida | Implementación técnica usando JPA y PostgreSQL. |

---

### Especificaciones Técnicas

| Tecnología | Versión |
| :--- | :--- |
| Java | 21 (Amazon Corretto) |
| Spring Boot | 4.0.5 |
| Spring Data JPA | 4.0.4 |
| PostgreSQL | 15 o superior |
| Hibernate ORM | 7.2.7 |
| Gradle | 8.x |

---

### Configuración de Base de Datos

El microservicio utiliza una instancia de PostgreSQL. La tabla se genera automáticamente mediante la propiedad ddl-auto: update.

**Configuración en application.yaml:**
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/postgres
    username: postgres
    password: TU_CONTRASENA
  jpa:
    hibernate:
      ddl-auto: update
server:
  port: 8083
```

---

### Endpoints de la API

Base URL: `http://localhost:8083/api/academico/tarea`

1.  **Registrar tarea (POST /save)**
    * Crea una nueva tarea con estado completada en false por defecto.
2.  **Listar todas las tareas (GET /all)**
    * Retorna el listado completo de registros.
3.  **Listar tareas pendientes (GET /pendientes)**
    * Filtra únicamente las tareas cuyo estado es completada: false.
4.  **Buscar por ID (GET /get/{tareaId})**
    * Recupera el detalle de una tarea específica.
5.  **Marcar como completada (PATCH /completar/{tareaId})**
    * Cambia el estado de la tarea. Si ya está completada, retorna error 409.
6.  **Eliminar tarea (DELETE /delete/{tareaId})**
    * Remueve el registro del sistema.

---

### Reglas de Negocio y Seguridad

#### Validación de Reglas
* El título y el tareaId son campos obligatorios.
* Toda tarea nueva se inicializa como pendiente de forma automática.
* No se permiten acciones de completar sobre tareas que ya poseen ese estado.

#### Controles OWASP ASVS 4.0.3
* **V5.1.3**: Validación de todas las entradas en la capa de UseCase.
* **V7.4.1**: Manejo de errores que evita la exposición de trazas de pila (stack traces).
* **V1.1.2**: Arquitectura que garantiza que toda petición pase por la lógica de dominio.
* **V8.2.1**: Restricciones de integridad en base de datos mediante anotaciones Column(nullable=false).

---

