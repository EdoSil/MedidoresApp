# MedidoresApp

Aplicación Android desarrollada en **Kotlin** utilizando **Jetpack Compose**, orientada al registro y visualización de mediciones de servicios básicos como **agua, luz y gas**.

El objetivo de la aplicación es permitir al usuario ingresar nuevas mediciones y consultar un historial persistente de registros, aplicando buenas prácticas de arquitectura y desarrollo Android moderno.

---

## Funcionalidades principales

- Registro de mediciones (agua, luz y gas)
- Selección de fecha mediante calendario
- Visualización de historial de mediciones
- Persistencia de datos local con SQLite (Room)
- Soporte de idioma español e inglés
- Interfaz construida completamente con Jetpack Compose

---

## Arquitectura

La aplicación está estructurada siguiendo una separación clara de responsabilidades:

### Capa de UI
- Pantallas creadas con Jetpack Compose
- Navegación entre pantallas con Navigation Compose
- Manejo de estado de interfaz mediante `StateFlow`

### ViewModel
- Gestión del estado de la aplicación
- Comunicación entre la UI y la capa de datos
- Uso de corrutinas para operaciones asíncronas

### Capa de Datos
- **Room** como motor de persistencia
- Entity, DAO, Database y Repository
- Uso de Flow para observar cambios en la base de datos

---

## Tecnologías utilizadas

- Kotlin
- Jetpack Compose
- Material 3
- ViewModel + StateFlow
- Room (SQLite)
- Navigation Compose
- Gradle Version Catalog (TOML)

---

## Internacionalización

La aplicación soporta múltiples idiomas mediante recursos de texto:

- Español (por defecto)
- Inglés

Los textos se gestionan mediante `strings.xml` en:
- `res/values/`
- `res/values-en/`

---

## Ejecución del proyecto

1. Clonar el repositorio
2. Abrir el proyecto en Android Studio
3. Sincronizar Gradle
4. Ejecutar en emulador o dispositivo físico (API 24+)

---

## Autor

**Eduardo Silva**  
Proyecto académico – Desarrollo de aplicaciones Android

---
