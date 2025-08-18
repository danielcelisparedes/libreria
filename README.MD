# Test de cambio

# 📚 Literalura

> Aplicación de consola en Java + Spring Boot que permite consultar libros desde la API [Gutendex](https://gutendex.com) y almacenarlos en una base de datos PostgreSQL.

---

## 🛠 Tecnologías utilizadas

- Java 17
- Spring Boot 3.2.4
- Spring Data JPA
- PostgreSQL
- Maven
- RestTemplate (para consumir API)

---

## 🚀 Funcionalidades principales

1. Buscar y registrar libro por título (desde Gutendex API).
2. Listar libros registrados en base de datos.
3. Listar autores registrados.
4. Listar autores vivos en un año específico.
5. Listar libros por idioma (`ES`, `EN`, `PT`, `FR`, etc.).

---

## ⚙️ Requisitos

- Java 17 instalado
- PostgreSQL en ejecución
- Maven instalado
- Base de datos `literalura` creada

---

## 🐘 Configura la base de datos PostgreSQL

1. Asegúrate de tener una base de datos llamada `literalura`:

```sql
CREATE DATABASE literalura;
```

2. Cambia las credenciales en el archivo `src/main/resources/application.properties`:

```properties
spring.datasource.username=postgres
spring.datasource.password=tu_contraseña
```

---

## 📦 Instalación y ejecución

1. Clona el repositorio:

```bash
git clone https://github.com/tu-usuario/literalura.git
cd literalura
```

2. Compila el proyecto:

```bash
mvn clean install
```

3. Ejecuta la aplicación:

```bash
mvn spring-boot:run
```

> Al iniciar, se abrirá un menú interactivo en la consola.

---

## 📋 Estructura del proyecto

```
literalura/
├── model/         → Entidades JPA (Libro, Autor)
├── repository/    → Interfaces JpaRepository
├── service/       → Lógica de negocio y consumo de API
├── dto/           → Estructuras para mapear JSON de la API
├── app/           → Menú principal e interacción por consola
├── config/        → Beans de configuración (como RestTemplate)
└── resources/
    └── application.properties
```

---

## 🌐 API utilizada

- [Gutendex API](https://gutendex.com/)  
  Basada en el Proyecto Gutenberg, con miles de libros de dominio público.

---

## ✅ Créditos

Desarrollado como parte del desafío back-end de **Oracle Next Education** en colaboración con **Alura Latam**.
