# Pomodoro Study Focus - Aplicación de Gestión de Estudio

Aplicación móvil Android para mejorar hábitos de estudio, reducir el uso excesivo de TikTok y gestionar el tiempo mediante la técnica Pomodoro y metas SMART.

## 📱 Características Principales

### 1. Temporizador Pomodoro
- Sesiones de trabajo de 25 minutos (personalizable)
- Descansos cortos de 5 minutos
- Descansos largos de 15 minutos cada 4 sesiones
- Notificaciones y alertas
- Servicio en segundo plano
- Estadísticas de sesiones completadas

### 2. Bloqueo de TikTok
- Bloqueo temporal durante sesiones de estudio
- Superposición de pantalla cuando se intenta abrir TikTok
- Servicio de accesibilidad para detección de apps
- Contador de bloqueos en estadísticas

### 3. Gestión de Tareas
- Tareas diarias y semanales
- Prioridades (Alta, Media, Baja)
- Estados (Pendiente, En Progreso, Completada)
- Contador de pomodoros por tarea
- Sincronización con Firebase Firestore

### 4. Metas SMART
- **S**pecific (Específica)
- **M**easurable (Medible)
- **A**chievable (Alcanzable)
- **R**elevant (Relevante)
- **T**ime-bound (Con límite de tiempo)
- Seguimiento de progreso (0-100%)
- Categorías: Académica, Personal, Profesional

### 5. Estadísticas y Reportes
- Tiempo total de estudio
- Sesiones completadas
- Tareas completadas
- Racha de días consecutivos
- Gráficas con MPAndroidChart
- Resumen diario, semanal y mensual

## 🛠️ Tecnologías Utilizadas

### Android App
- **Kotlin** - Lenguaje de programación
- **Room** - Base de datos local SQLite
- **Firebase Auth** - Autenticación de usuarios
- **Firebase Firestore** - Base de datos en la nube
- **Firebase Storage** - Almacenamiento de imágenes
- **Firebase Cloud Messaging** - Notificaciones push
- **Retrofit** - Cliente HTTP para API REST
- **Coroutines** - Programación asíncrona
- **ViewModel & LiveData** - Arquitectura MVVM

### Backend
- **Spring Boot 3.2** - Framework backend
- **Kotlin** - Lenguaje de programación
- **Spring Data JPA** - ORM para base de datos
- **PostgreSQL** - Base de datos relacional
- **Firebase Admin SDK** - Integración con Firebase

## 🎨 Paleta de Colores

- Primary: #4991AC
- Primary Light: #8CDAD5
- Secondary: #D3F6E9
- Accent: #FFF5D2
- Highlight: #DC0095

## 🚀 Instalación

### Android App
```bash
cd android
./gradlew build
```

### Backend
```bash
cd backend-springboot
./gradlew bootRun
```

## 📝 Estructura del Proyecto

```
proyecto_postgrado_pomodoro/
├── android/                      # Aplicación Android nativa
│   └── app/src/main/
│       ├── java/com/example/proyecto_postgrado_pomodoro/
│       │   ├── data/            # Capa de datos
│       │   ├── domain/          # Lógica de negocio
│       │   ├── ui/              # Interfaz de usuario
│       │   ├── services/        # Servicios Android
│       │   └── utils/           # Utilidades
│       └── res/                 # Recursos (layouts, colores, strings)
└── backend-springboot/          # Backend Spring Boot
    └── src/main/kotlin/com/example/pomodorobackend/
        ├── controller/          # Controladores REST
        ├── model/               # Modelos de datos
        ├── repository/          # Repositorios JPA
        └── service/             # Servicios de negocio

```

## 🔐 Configuración Firebase

1. Crear proyecto en Firebase Console
2. Descargar google-services.json
3. Colocar en android/app/
4. Configurar Authentication, Firestore y Cloud Messaging

## 📱 Permisos Requeridos

- INTERNET
- ACCESS_NETWORK_STATE
- POST_NOTIFICATIONS
- SYSTEM_ALERT_WINDOW (para bloqueo de TikTok)
- PACKAGE_USAGE_STATS
- FOREGROUND_SERVICE

## 👥 Autor

Proyecto de Postgrado 2025 - Desarrollo de Aplicaciones Móviles

## 📄 Licencia

Proyecto académico
