# Tienda 🛒

Proyecto personal desarrollado con el objetivo de fortalecer mis conocimientos como **Desarrollador Backend Java**, aplicando buenas prácticas de desarrollo mientras construyo una aplicación web completa.

Inicialmente el proyecto comenzó como una **API REST** para practicar Spring Boot y el desarrollo backend. Conforme avanzó el desarrollo, evolucionó hacia una aplicación web incorporando un frontend desarrollado con **HTML, CSS y JavaScript**, consumiendo la API mediante peticiones HTTP.

El objetivo principal no es construir una tienda lista para producción, sino desarrollar un proyecto que me permita practicar tecnologías utilizadas en el desarrollo profesional y documentar mi proceso de aprendizaje.

---

# 🚀 Tecnologías

## Backend

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven

## Base de Datos

- MariaDB

## Frontend

- HTML5
- CSS3
- JavaScript (ES Modules)
- Fetch API

## Herramientas

- Git
- GitHub
- Postman
- IntelliJ IDEA
- Vim

---

# 📂 Arquitectura

```text
Frontend (HTML + CSS + JavaScript)
            │
            │ Fetch API
            ▼
      Spring Boot REST API
            │
            ▼
         Service Layer
            │
            ▼
        Repository Layer
            │
            ▼
           MariaDB
```

---

# 📁 Estructura del proyecto

```text
Tienda/

backend/
│
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
└── config/

frontend/
│
├── css/
├── img/
├── js/
│   ├── api.js
│   ├── productos.js
│   ├── producto.js
│   └── util.js
│
├── index.html
└── producto.html
```

---

# ✨ Funcionalidades implementadas

## Backend

### Categorías

- CRUD completo
- Activación y desactivación lógica

### Marcas

- CRUD completo
- Activación y desactivación lógica

### Productos

- CRUD completo
- Consulta de productos activos
- Consulta por ID

### Usuarios

- CRUD completo
- Roles mediante `Enum`
- Activación y desactivación lógica

---

## Frontend

### Catálogo

- Listado dinámico de productos
- Imagen del producto
- Nombre
- Precio
- Navegación hacia la vista detalle

### Vista detalle

- Consulta de un producto mediante su ID
- Imagen
- Nombre
- Descripción
- Precio
- Stock disponible
- Botones para compra y carrito *(pendientes de implementación)*

---

# ⚙️ Instalación

## 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
```

## 2. Configurar la base de datos

Crear una base de datos en MariaDB y configurar las credenciales en:

```text
application.properties
```

## 3. Ejecutar el Backend

Desde IntelliJ IDEA o utilizando Maven.

El servidor iniciará en:

```text
http://localhost:8080
```

## 4. Ejecutar el Frontend

Desde la carpeta `frontend`:

```bash
python3 -m http.server 8081
```

Abrir posteriormente:

```text
http://localhost:8081
```

---

# 📌 Estado del proyecto

## Backend

- ✅ API REST funcional
- ✅ Arquitectura por capas
- ✅ Persistencia con Spring Data JPA
- ✅ CRUD de entidades principales

## Frontend

- ✅ Catálogo de productos
- ✅ Vista de detalle
- 🚧 Carrito de compras
- 🚧 Flujo de compra
- 🚧 Panel de administración

---

# 📖 Aprendizajes

Durante el desarrollo de este proyecto he reforzado conocimientos sobre:

- Arquitectura REST
- Spring Boot
- Spring Data JPA
- JavaScript moderno
- Manipulación del DOM
- Fetch API
- Flexbox
- Comunicación Frontend - Backend
- Configuración de CORS
- Organización del código mediante módulos

---

# 🎯 Próximas funcionalidades

- Carrito de compras
- Gestión de órdenes
- Historial de compras
- Panel de administración
- Gestión de inventario
- Autenticación de usuarios
- Mejoras visuales de la interfaz

---

# 👨‍💻 Autor

**Guillermo Andrés Domínguez Morán**

Proyecto desarrollado con fines de aprendizaje, práctica y fortalecimiento de habilidades como desarrollador Backend Java.
