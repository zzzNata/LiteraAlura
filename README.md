# 📚 Literalura - Catálogo de Libros

¡Bienvenido a **Literalura**! Una aplicación de consola desarrollada en Java con Spring Boot que permite gestionar un catálogo de libros consumiendo datos de la API de [Gutendex](https://gutendex.com/). 

El proyecto permite buscar libros, registrar autores, filtrar por idiomas y consultar estadísticas, todo con persistencia en una base de datos relacional.

## 🚀 Funcionalidades

* **Búsqueda de Libros por Título:** Consulta la API de Gutendex y registra el libro y su autor de forma inteligente.
* **Gestión de Autores:** Evita la duplicidad de autores en la base de datos al registrar nuevos libros.
* **Listados Completos:** Visualización de todos los libros y autores guardados.
* **Filtros Avanzados:**
    * Búsqueda de autores vivos en un año determinado.
    * Filtrado de libros por idioma (Español, Inglés, Francés, Portugués).
* **Estadísticas:** Top 5 de libros más descargados.
* **Búsqueda Externa:** Localización de autores directamente desde la API web.
* **Menú Resiliente:** Validación de entradas para evitar cierres inesperados por errores de usuario.

## 🛠️ Tecnologías Utilizadas

* **Java 17**
* **Spring Boot 3**
* **Spring Data JPA**
* **PostgreSQL** (Base de datos relacional)
* **Jackson** (Manipulación de JSON)
* **API Gutendex** (Fuente de datos externa)

## 🏗️ Arquitectura y Desafíos Técnicos

### 1. Persistencia Relacional
Uno de los mayores retos fue manejar la relación `@ManyToOne` entre `Libro` y `Autor`. Se implementó una lógica de guardado manual para asegurar que:
- Si un autor ya existe, se vincula al nuevo libro sin duplicarse.
- Si es un autor nuevo, se registra primero para mantener la integridad referencial.

### 2. Consumo de API y Streams
Se utilizó `HttpClient` para las peticiones asíncronas y la API de **Streams de Java** para filtrar, mapear y procesar los datos provenientes del JSON de forma eficiente, incluyendo el uso de `flatMap` para la gestión de listas anidadas.

## 📋 Requisitos Previos

1.  JDK 17 o superior.
2.  Maven.
3.  PostgreSQL instalado y configurado.

## 🔧 Configuración

Clona el repositorio y configura tu archivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tu_base_de_datos
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
