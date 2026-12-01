# SmartProcure - Módulo Consola Java 17 + JDBC

Aplicación de consola en Java 17 y Maven (con Maven Wrapper incluido) para la gestión CRUD de proveedores mediante JDBC hacia MySQL de XAMPP.

## Requisitos previos

- **Java 17 o superior** (`java -version`).
- **XAMPP** con el servicio **MySQL** en ejecución (puerto `3306`, usuario `root`, sin contraseña).
- Conexión a internet la primera vez que ejecutes el Maven Wrapper para descargar Apache Maven y `mysql-connector-j`.

## Estructura del proyecto

```text
standalone-java/
├── .mvn/wrapper/maven-wrapper.properties
├── mvnw
├── mvnw.cmd
├── pom.xml
├── schema.sql
├── README.md
└── src/main/java/com/smartprocure/
    ├── Conexion.java
    ├── Proveedor.java
    ├── ProveedorDAO.java
    └── Main.java
```

## Pasos para ejecutarlo

### 1. Iniciar MySQL en XAMPP y crear la base de datos

1. Abre el panel de control de **XAMPP** e inicia **MySQL**.
2. Abre **phpMyAdmin** (`http://localhost/phpmyadmin`) o la consola de MySQL.
3. Importa o ejecuta el script [`schema.sql`](schema.sql) para crear la base `smartprocure`, la tabla `proveedor` y los 3 proveedores de ejemplo.

Desde la terminal de XAMPP también puedes ejecutar:

```bash
mysql -u root < schema.sql
```

### 2. Compilar y ejecutar con Maven Wrapper

Ubícate dentro de la carpeta `standalone-java/`:

```bash
cd standalone-java
```

**En Windows (PowerShell o CMD):**

```powershell
.\mvnw.cmd compile exec:java
```

**En Git Bash / Linux / macOS:**

```bash
./mvnw compile exec:java
```

### 3. Opciones del menú

Una vez iniciada la aplicación verás el menú interactivo:

1. **Crear proveedor**
2. **Listar proveedores**
3. **Buscar proveedor por NIT**
4. **Actualizar proveedor**
5. **Eliminar proveedor**
0. **Salir**
