# 🌤️ Weather Challenge App

Aplicación Android desarrollada en **Kotlin + Jetpack Compose** que consume la API pública de **OpenWeatherMap** para mostrar el clima actual según la ubicación del dispositivo.

---

## 🚀 Instrucciones para compilar y ejecutar

1. Cloná el repositorio:
   ```bash
   git clone https://github.com/DevMcGann/ChallengeWeatherApi.git

Abrí el proyecto en Android Studio (Koala o superior).

Esperá a que finalice la sincronización de Gradle.

Ejecutá la app:

En un dispositivo físico, asegurate de otorgar permisos de ubicación.

O usá un emulador con servicios de Google Play habilitados.

🔑Agrega tu API KEY en local.properties:
OPEN_WEATHER_API_KEY=tu_api_key_aquí



📱 Requisitos mínimos

Versión mínima de Android: 8.0 (API 26)
Versión recomendada: Android 13 (API 33) o superior
Lenguaje: Kotlin
UI Toolkit: Jetpack Compose



Capas principales

Domain:
Contiene los modelos de negocio (Weather), los casos de uso (GetCurrentWeatherUseCase) y la abstracción de los repositorios (WeatherRepository).

Data:
Implementa la lógica de red con Ktor Client, mapea DTOs a modelos de dominio y maneja errores (WeatherRepositoryImpl).

Presentation:
Usa Jetpack Compose + ViewModel. Se encarga del ciclo de UI, permisos de ubicación y estados (WeatherUiState).

Core:
Contiene utilidades compartidas como manejo de Dispatchers, LocationProvider y formateo de fechas.

DI:
Módulos de Koin para inyección de dependencias.








Como funciona el ViewModel?



# ¿Qué hace este ViewModel?

1. **Pedir el clima**

* **Por coordenadas concretas**: `load(lat, lon)` cuando ya sabés dónde mirar.
* **Por ubicación del teléfono**: `loadFromDeviceLocation()` cuando querés “mi ubicación”.

2. **Contar en qué estado está la pantalla**

* **Cargando** (`loading = true`): para que la UI muestre un spinner y no cosas viejas.
* **Listo con datos** (`data`): cuando llegó el clima y la pantalla puede dibujarlo.
* **Con error** (`error`): si pasó algo (sin señal, permisos negados, ubicación apagada, etc.).

3. **Recordar lo último que hiciste**

* Guarda la **última latitud/longitud** y si la última búsqueda fue **“con mi ubicación”** o **por coordenadas**.
* Esto sirve para el botón **Reintentar**: vuelve a hacer **la misma acción** sin que el usuario reingrese nada.

---

# ¿Por qué existe “Reintentar”?

Porque en el mundo real pasan cosas:

* Se corta el internet un segundo.
* El GPS tarda en fijar la posición.
* La API responde con un error puntual.

El **retry** evita que el usuario tenga que repetir pasos. Si la última vez usaste “mi ubicación”, vuelve a intentarlo igual. Si la última vez pasaste coordenadas, repite esa consulta. Es calidad de vida para el usuario.

---

# ¿Qué hace en cada camino?

## A) `load(lat, lon)`

1. Marca “**cargando**”.
2. Pide el clima para esas coordenadas.
3. Si sale bien, publica **datos**; si falla, publica **error**.

## B) `loadFromDeviceLocation(onLocationDisabled)`

1. Marca “**cargando**”.
2. Verifica si la **ubicación del teléfono está activada**.

   * Si está **apagada**, dispara `onLocationDisabled()` para llevar al usuario a activarla y publica un **error específico** (`LocationDisabled`).
3. Si está encendida, pide **una única ubicación** al proveedor (el “ping” de GPS/red).

   * Si no obtiene nada, publica **error**.
   * Si obtiene coordenadas, pide el clima y publica **datos** o **error** según corresponda.

## C) `onPermissionDenied()`

* Si el usuario **no otorgó permisos** de ubicación, el VM deja un **error claro** (`PermissionDenied`) para que la UI muestre un mensaje útil.

## D) `retry()`

* Si la última vez fue con **mi ubicación** → vuelve a `loadFromDeviceLocation()`.
* Si la última vez fue con **coordenadas** → vuelve a `load(lat, lon)`.
* Si **no hay nada que reintentar** → publica un error informativo (“no hay operación previa”).

---

# ¿Qué gana el usuario con esto?

* **Pantalla predecible**: siempre sabe si está cargando, si hay datos o si hubo un problema.
* **Menos fricción**: con **Reintentar** no reescribe nada.
* **Mensajes útiles**: distingue entre “falta permiso”, “ubicación desactivada”, “sin internet”, etc.
* **Rapidez**: solo pide **una** ubicación y va directo al clima, sin vueltas.


👨‍💻 Autor

Gabriel McGann


