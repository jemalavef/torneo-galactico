# Torneo Galáctico

## Descripción

Torneo Galáctico es una aplicación web que permite simular combates entre diferentes especies, llevar un registro de los combates y mostrar un ranking de especies.  
El sistema está compuesto por un **backend en Spring Boot** y un **frontend en Angular**.

## Estructura del proyecto
torneo/
│
├── torneo-galactico-backend/ # Backend (Spring Boot)
└── torneo-galactico-frontend/ # Frontend (Angular)

## Requisitos

### Backend
- Java 17 o superior
- Maven
- Base de datos configurada (puede ser H2, MySQL, PostgreSQL según tu configuración)

### Frontend
- Node.js 18 o superior
- Angular CLI 16 o superior

## Instalación y ejecución

### Backend

1. Abrir una terminal en la carpeta `torneo-galactico-backend`
2. Compilar el proyecto:
### Ejecuta la aplicacion:

mvn spring-boot:run

La API estará disponible en http://localhost:8080/api

### frontend
1. Abrir una terminal en la carpeta `torneo-galactico-frontend`
2. Instalar dependencias:
npm install
### ejecuta la aplicacion:
ng serve

El fronend estara disponible en http://localhost:4200
```bash