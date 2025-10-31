# 🌤️ Weather Challenge App

Aplicación Android desarrollada en **Kotlin + Jetpack Compose** que consume la API pública de **OpenWeatherMap** para mostrar el clima actual según la ubicación del dispositivo.

---

##  Instrucciones para compilar y ejecutar

1. Cloná el repositorio:
   ```bash
   git clone https://github.com/DevMcGann/WeatherChallengeClean.git
Abrí el proyecto en Android Studio Koala (o superior).

Esperá a que finalice la sincronización de Gradle.

Ejecutá la app:

En un dispositivo físico, asegurate de otorgar permisos de ubicación.

O usá un emulador con servicios de Google Play habilitados.

## Agregá tu API KEY en local.properties:

ini
Copiar código
OPEN_WEATHER_API_KEY=tu_api_key_aquí



## Requisitos mínimos

Versión mínima de Android: 8.0 (API 26)
Versión recomendada: Android 13 (API 33) o superior
Lenguaje: Kotlin
UI Toolkit: Jetpack Compose




---------------


## Arquitectura del proyecto

El proyecto sigue una arquitectura limpia (Clean Architecture) dividida en capas:

Domain

Contiene los modelos de negocio (Weather), los casos de uso (GetCurrentWeatherUseCase) y la abstracción del repositorio (WeatherRepository).

Data

Implementa la lógica de red con Ktor Client.

Mapea DTOs a modelos de dominio.

Maneja los errores específicos a través de la sealed class WeatherError.

Presentation

Implementada con Jetpack Compose y ViewModel.

Gestiona el ciclo de UI, permisos de ubicación y estado de pantalla mediante WeatherUiState.

Core

Incluye utilidades compartidas como:

LocationProvider (para obtener la ubicación actual del dispositivo)

Dispatchers y helpers generales

DI

Usa Koin para la inyección de dependencias entre las capas.


-----------


## Lógica del ViewModel


Obtener el clima

Por coordenadas: load(lat, lon)

Por ubicación del dispositivo: loadFromDeviceLocation()

Controlar estados

loading = true: muestra el indicador de carga.

data: contiene el clima obtenido.

error: representa distintos tipos de error (Network, Http, Serialization, PermissionDenied, etc.).

Mostrar mensajes claros

Cada tipo de error se traduce a un mensaje localizado (strings.xml) para la UI.


---------------

## Manejo de errores (WeatherError)

La app distingue varios tipos de error para dar mejor feedback:

Tipo de error	Descripción
Network:	Fallo de conexión a Internet.
Http(code):	Error HTTP recibido desde el servidor.
Serialization:	Error al parsear los datos recibidos.
IncompleteData: Faltan datos esenciales en la respuesta.
PermissionDenied: El usuario no otorgó permisos de ubicación.
LocationDisabled: La ubicación del dispositivo está desactivada.
Unknown: Error no identificado.
None: Estado sin error.


--------------------

## Autor
Gabriel McGann


