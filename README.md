# VitairosM-backend

Servicio backend desarrollado en Spring Boot (`registros-servicio`) para gestionar registros emocionales y dar soporte a la aplicación móvil **VITAIROS-M**.

## Estructura y stack
* **Framework:** Spring Boot (Maven con `mvnw` / `mvnw.cmd` y `pom.xml`)
* **Controlador principal:** `RegistroEmocionalController` (con entidad y repositorio asociados en `src/`)
* **Persistencia:** Base de datos H2 (incluye archivo local `data/vitairosdb.mv.db` y configuración en `application.properties`)
* **Puerto por defecto:** `8080`

## Relación con el frontend
* Complementa al repositorio **VITAIROS-M** (`VitairosM`), conectado desde el cliente Android.

## Autor
* **chi24724** (`bastia.figueroa@duocuc.cl`)
