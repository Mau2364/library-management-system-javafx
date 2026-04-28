# 📚 Sistema de Gestión de Biblioteca

Proyecto académico desarrollado en el **3er cuatrimestre de Ingeniería en Software**.

Aplicación de escritorio desarrollada en **JavaFX** para la gestión de una biblioteca.
Permite administrar libros, socios, préstamos, usuarios y reportes, con control de acceso por roles.


## 🚀 Características principales

* 🔐 **Autenticación de usuarios**

  * Inicio de sesión
  * Registro de usuarios
  * Control de acceso por roles (Admin / Bibliotecario)

* 📚 **Gestión de libros**

  * Agregar, editar y eliminar libros
  * Control de ejemplares y disponibilidad

* 👥 **Gestión de socios**

  * Registro de socios
  * Edición y eliminación

* 🔄 **Préstamos**

  * Registro de préstamos
  * Control de disponibilidad de libros

* 📊 **Reportes (Dashboard)**

  * Libros más prestados
  * Préstamos por mes
  * Estado de libros (disponibles vs prestados)
  * Socios con más préstamos


## 🛠️ Tecnologías utilizadas

* **Java 17+**
* **JavaFX**
* **MySQL**
* **JDBC**
* **FXML + CSS**
* Patrón **MVC (Modelo - Vista - Controlador)**

## 🗂️ Estructura del proyecto

src/
 ├── controllerfx/   # Controladores JavaFX
 ├── model/          # Entidades (Libro, Usuario, Socio, etc.)
 ├── repository/     # Acceso a datos (JDBC)
 ├── service/        # Lógica de negocio
 ├── util/           # Utilidades (Session, SceneManager)
 └── fxml/           # Vistas (interfaces gráficas)

## ⚙️ Configuración del proyecto

### 1. Clonar repositorio


git clone https://github.com/Mau2364/library-management-system-javafx


### 2. Configurar base de datos

Crear una base de datos en MySQL, por ejemplo:

sql
CREATE DATABASE biblioteca;

### 3. Configurar conexión

Editar la clase `Conexion.java`:

java
DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/biblioteca",
    "usuario",
    "contraseña"
);

### 4. Crear tablas principales

Ejemplo de tabla `libros`:

sql
CREATE TABLE libros (
    isbn VARCHAR(20) PRIMARY KEY,
    titulo VARCHAR(100),
    autor VARCHAR(100),
    editorial VARCHAR(100),
    anio INT,
    ejemplares INT,
    disponibles INT
);

### 5. Ejecutar el proyecto

Ejecutar la clase principal desde tu IDE (IntelliJ / NetBeans).


## 👤 Roles del sistema

| Rol           | Permisos                                              |
| ------------- | ----------------------------------------------------- |
| Admin         | Acceso total                                          |
| Bibliotecario | Acceso limitado (sin gestión de usuarios ni reportes) |


## 🧩 Arquitectura

El proyecto sigue el patrón MVC:

* **Model**: Entidades y lógica de datos
* **View**: Interfaces JavaFX (FXML)
* **Controller**: Controladores de eventos
* **Repository**: Acceso a datos con JDBC
* **Service**: Lógica de negocio


## 🧠 Autor

**Mauricio Bejarano**


## 📌 Notas

Este proyecto fue desarrollado con fines educativos como parte de un sistema de gestión de biblioteca.
