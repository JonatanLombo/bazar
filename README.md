# 🛍️ Sistema Bazar

## 📖 Descripción general

**Sistema Bazar** es una aplicación desarrollada en **Java con Spring Boot**, que permite gestionar los módulos de **productos, clientes y ventas**, implementando operaciones **CRUD (Crear, Leer, Actualizar y Eliminar)** para cada uno.

El proyecto utiliza **Spring Boot**, **Spring Data JPA**, y **MySQL** como base de datos relacional.  
La arquitectura está organizada en capas: `controller`, `service`, `repository`, `model` y `dto`, siguiendo las buenas prácticas de diseño para garantizar escalabilidad y mantenimiento.

---

## ⚙️ Tecnologías utilizadas

- **Java 17+**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **MySQL**
- **Lombok**
- **Postman (para pruebas de API)**

---

## 🧩 Estructura del proyecto

```
sistema_bazar/
│
├── src/
│   └── main/
│       ├── java/com/proyecto/bazar/
│       │   ├── controller/
│       │   │   ├── ClienteController.java
│       │   │   ├── ProductoController.java
│       │   │   └── VentaController.java
│       │   ├── dto/
│       │   │   ├── VentaDTO.java
│       │   │   ├── VentaEditDTO.java
│       │   │   └── VentaInfoDTO.java
│       │   ├── model/
│       │   │   ├── Cliente.java
│       │   │   ├── Producto.java
│       │   │   └── Venta.java
│       │   ├── repository/
│       │   │   ├── IClienteRepository.java
│       │   │   ├── IProductoRepository.java
│       │   │   └── IVentaRepository.java
│       │   ├── service/
│       │   │   ├── ClienteService.java
│       │   │   ├── IClienteService.java
│       │   │   ├── ProductoService.java
│       │   │   ├── IProductoService.java
│       │   │   ├── VentaService.java
│       │   │   └── IVentaService.java
│       │   └── BazarApplication.java
│       └── resources/
│           ├── static/
│           ├── templates/
│           └── application.properties
│
└── Bazar.postman_collection.json
```


## 🔗 Endpoints principales

### 🧍 Clientes
| Método | Endpoint | Descripción |
|:--------|:----------|:-------------|
| POST | `/clientes/crear` | Crea un nuevo cliente |
| GET | `/clientes/traer` | Lista todos los clientes |
| GET | `/clientes/traer/{id}` | Busca un cliente por su ID |
| PUT | `/clientes/editar` | Actualiza los datos de un cliente |
| DELETE | `/clientes/borrar/{id}` | Elimina un cliente |

### 📦 Productos
| Método | Endpoint | Descripción |
|:--------|:----------|:-------------|
| POST | `/productos/crear` | Crea un nuevo producto |
| GET | `/productos/traer` | Lista todos los productos |
| GET | `/productos/traer/escasos` | Lista todos los productos con menos de 5 unidades |
| GET | `/productos/traer/{id}` | Busca un producto por su ID |
| PUT | `/productos/editar` | Actualiza un producto |
| DELETE | `/productos/borrar/{id}` | Elimina un producto |

### 💰 Ventas
| Método | Endpoint | Descripción |
|:--------|:----------|:-------------|
| POST | `/ventas/crear` | Registra una nueva venta |
| GET | `/ventas/traer` | Lista todas las ventas |
| GET | `/ventas/traer/{id}` | Consulta una venta específica |
| GET | `/ventas/traer/productos/{id}` | Consulta los productos de una venta específica |
| PUT | `/ventas/editar/{id}` | Modifica una venta existente |
| DELETE | `/ventas/borrar/{id}` | Elimina una venta |

---

## 🧪 Pruebas con Postman

El repositorio incluye un archivo:

```
Bazar.postman_collection.json
```

Este archivo contiene todos los endpoints listos para probar (clientes, productos y ventas).  
Puedes importarlo directamente en **Postman** desde el menú:

**Import → File → Seleccionar `Bazar.postman_collection.json`**

---

## 🧰 Autor

Desarrollado por **Jonatan Lombo**  
Proyecto académico de práctica con **Spring Boot y MySQL**
