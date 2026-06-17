# Tienda API REST - Spring Boot & H2

Este proyecto es una API REST funcional construida con **Spring Boot, Maven y base de datos H2 en memoria** como parte del taller autónomo de desarrollo. Permite gestionar un catálogo básico de productos y el registro de pedidos con control de stock.

## Requisitos Previos
- **Java 17** o superior instalado (`java -version`).
- **Maven** instalado (`mvn -version`).
- **IDE** (VS Code, IntelliJ IDEA, o Spring Tool Suite).
- Cliente HTTP como **Postman**, **Insomnia** o la terminal para usar `curl`.

## Ejecución del Proyecto

Abre una terminal en la raíz del proyecto (`tienda-h2-springboot`) y ejecuta el siguiente comando de Maven:

```bash
mvn spring-boot:run
```

La aplicación se iniciará y estará disponible en el puerto `8080`.

## Endpoints Disponibles

### Módulo de Productos

#### 1. Listar todos los productos
**GET** `/api/productos`
```bash
curl http://localhost:8080/api/productos
```

#### 2. Crear un nuevo producto
**POST** `/api/productos`
```bash
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d "{\"nombre\":\"Laptop Lenovo\",\"precio\":2800.00,\"stock\":10}"
```

#### 3. Buscar producto por ID
**GET** `/api/productos/{id}`
```bash
curl http://localhost:8080/api/productos/1
```

### Módulo de Pedidos

#### 1. Crear un pedido (Descuenta el stock automáticamente)
**POST** `/api/pedidos`
```bash
curl -X POST http://localhost:8080/api/pedidos \
  -H "Content-Type: application/json" \
  -d "{\"cliente\":\"Joaquin\",\"productoId\":1,\"cantidad\":2}"
```
*(Si intentas crear un pedido con una cantidad mayor al stock disponible, la aplicación retornará un error).*

#### 2. Listar todos los pedidos
**GET** `/api/pedidos`
```bash
curl http://localhost:8080/api/pedidos
```

## Base de Datos H2
La aplicación utiliza H2 como base de datos en memoria. Todos los datos se borran cuando detienes la aplicación. Para ver los datos ingresados:

1. Abre en tu navegador web: `http://localhost:8080/h2-console`
2. Configura los accesos:
   - **JDBC URL:** `jdbc:h2:mem:tienda_db`
   - **User Name:** `sa`
   - **Password:** *(dejar vacío)*
3. Haz clic en **Connect**.
4. Puedes ejecutar consultas SQL como `SELECT * FROM PRODUCTO;` o `SELECT * FROM PEDIDO;`.
