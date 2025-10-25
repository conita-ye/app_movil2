# Aplicación Móvil Android - Indicadores de Logro IL2

## 📱 Descripción
Aplicación Android desarrollada en Kotlin con Jetpack Compose que implementa todos los indicadores de logro IL2.1 a IL2.4, demostrando principios de usabilidad, gestión de estado, almacenamiento local y acceso a recursos nativos.

## 🏗️ Arquitectura

### Patrones Implementados
- **MVVM (Model-View-ViewModel)**: Separación clara de responsabilidades
- **Repository Pattern**: Abstracción de acceso a datos
- **Dependency Injection**: Uso de Hilt para inyección de dependencias
- **Clean Architecture**: Separación en capas (Data, Domain, Presentation)

### Estructura del Proyecto
```
app/src/main/java/app_movil2/com/
├── data/                    # Capa de datos
│   ├── model/              # Entidades de datos
│   ├── dao/                # Data Access Objects
│   ├── database/           # Configuración de Room
│   └── repository/         # Repositorios
├── domain/                 # Capa de dominio
│   └── service/           # Servicios de negocio
├── presentation/          # Capa de presentación
│   ├── screen/           # Pantallas de la UI
│   ├── viewmodel/        # ViewModels
│   └── navigation/        # Navegación
├── di/                   # Inyección de dependencias
└── ui/theme/             # Temas y estilos
```

## 🎯 Indicadores de Logro Implementados

### IL2.1 - Interfaces Móviles Estructuradas ✅
- **Principios de Usabilidad**: Navegación intuitiva con Material Design 3
- **Jerarquía Visual**: Uso de tipografía, colores y espaciado consistente
- **Adaptabilidad**: Diseño responsivo que se adapta a diferentes tamaños de pantalla
- **Formularios Validados**: Validación en tiempo real con retroalimentación visual
- **Navegación Coherente**: Sistema de navegación unificado entre pantallas

### IL2.2 - Funcionalidades Visuales ✅
- **Estructuras de Programación**: Uso de Composable functions y State Management
- **Lógica de Control**: ViewModels con StateFlow para gestión de estado
- **Gestión de Estado**: Estado reactivo con Compose State y ViewModel
- **Coherencia Visual**: Respuesta consistente entre interacción y respuesta visual

### IL2.3 - Almacenamiento Local y Patrones Arquitectónicos ✅
- **Almacenamiento Local**: Room Database para persistencia de datos
- **Patrones Arquitectónicos**: MVVM, Repository, Dependency Injection
- **Herramientas Colaborativas**: Hilt para DI, Navigation Compose
- **Mantenibilidad**: Código estructurado y documentado

### IL2.4 - Acceso a Recursos Nativos ✅
- **Cámara**: Integración con CameraX para captura de imágenes
- **Permisos**: Manejo seguro de permisos del sistema
- **Recursos del Dispositivo**: Acceso a cámara y almacenamiento
- **Integración Segura**: Validación de permisos antes del acceso

## 🚀 Funcionalidades

### Pantallas Implementadas
1. **Pantalla Principal**: Dashboard con resumen de datos
2. **Gestión de Usuarios**: CRUD completo con formularios validados
3. **Gestión de Tareas**: Sistema de tareas con prioridades y estados
4. **Cámara**: Acceso a recursos nativos del dispositivo

### Características Técnicas
- **Base de Datos**: Room con entidades User y Task
- **Navegación**: Navigation Compose con rutas definidas
- **Estado**: StateFlow y Compose State para reactividad
- **Validación**: Formularios con validación en tiempo real
- **Permisos**: Manejo seguro de permisos de cámara y almacenamiento

## 🛠️ Tecnologías Utilizadas

### Core
- **Kotlin** 2.0.21
- **Jetpack Compose** (BOM 2024.09.00)
- **Material Design 3**

### Arquitectura
- **Hilt** para Dependency Injection
- **Room** para base de datos local
- **Navigation Compose** para navegación
- **ViewModel** para gestión de estado

### Recursos Nativos
- **CameraX** para acceso a cámara
- **Accompanist Permissions** para manejo de permisos
- **Coil** para carga de imágenes

## 📦 Dependencias Principales

```kotlin
// Navigation
implementation("androidx.navigation:navigation-compose:2.7.7")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

// Room Database
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")

// Hilt
implementation("com.google.dagger:hilt-android:2.48")

// Camera
implementation("androidx.camera:camera-core:1.3.1")
implementation("androidx.camera:camera-camera2:1.3.1")

// Permissions
implementation("com.google.accompanist:accompanist-permissions:0.32.0")
```

## 🎨 Características de UI/UX

### Diseño
- **Material Design 3**: Componentes modernos y consistentes
- **Tema Personalizado**: Colores y tipografía personalizados
- **Modo Oscuro**: Soporte automático basado en sistema
- **Responsive**: Adaptación a diferentes tamaños de pantalla

### Interacciones
- **Retroalimentación Visual**: Estados de carga, errores y éxito
- **Validación en Tiempo Real**: Formularios con validación inmediata
- **Navegación Fluida**: Transiciones suaves entre pantallas
- **Accesibilidad**: Soporte para lectores de pantalla

## 🔧 Configuración del Proyecto

### Requisitos
- Android Studio Hedgehog o superior
- SDK mínimo: 24 (Android 7.0)
- SDK objetivo: 36 (Android 14)
- Kotlin 2.0.21

### Instalación
1. Clonar el repositorio
2. Abrir en Android Studio
3. Sincronizar dependencias
4. Ejecutar en dispositivo o emulador

## 📱 Capturas de Pantalla

La aplicación incluye:
- Dashboard principal con resumen de datos
- Formularios de usuarios con validación
- Gestión de tareas con prioridades
- Acceso a cámara con permisos

## 🧪 Testing

- **Tests Unitarios**: Ejemplos básicos implementados
- **Tests de Instrumentación**: Verificación de contexto de aplicación
- **Testing de UI**: Preparado para pruebas de interfaz

## 📈 Próximas Mejoras

- Implementación de notificaciones
- Sincronización con servicios web
- Mejoras en la experiencia de usuario
- Tests más completos

## 👨‍💻 Desarrollo

Esta aplicación demuestra la implementación completa de los indicadores de logro IL2.1 a IL2.4, mostrando:

- **Diseño de interfaces** con principios de usabilidad
- **Funcionalidades visuales** con gestión de estado
- **Almacenamiento local** con patrones arquitectónicos
- **Acceso a recursos nativos** de forma segura

Cada componente está diseñado para ser mantenible, escalable y seguir las mejores prácticas de desarrollo Android.
