# 🛒 ¿Qué Compramos Hoy?

Una aplicación móvil moderna para Android desarrollada en **Kotlin** que te ayuda a organizar tus compras de manera inteligente y eficiente.

## 📱 Descripción

**¿Qué Compramos Hoy?** es una aplicación de gestión de listas de compras que permite a los usuarios crear, organizar y gestionar sus compras diarias de forma intuitiva. Con una interfaz moderna basada en Material Design, la app facilita la planificación de compras y el control del presupuesto.

## ✨ Características Principales

### 🎯 **Funcionalidades Core**
- **Gestión de Listas de Compras**: Crear, editar y eliminar listas personalizadas
- **Catálogo de Productos**: Base de datos de productos con categorías organizadas
- **Control de Presupuesto**: Seguimiento de gastos estimados vs reales
- **Categorización Inteligente**: Productos organizados por categorías (Frutas, Carnes, Lácteos, etc.)
- **Historial de Compras**: Registro completo de compras anteriores

### 🛍️ **Gestión de Productos**
- **Añadir Productos**: Crear productos personalizados con precios estimados
- **Categorías Predefinidas**: 8 categorías principales para mejor organización
- **Información Detallada**: Nombre, descripción, precio, marca, código de barras
- **Unidades de Medida**: Soporte para diferentes unidades (kg, litros, unidades)

### 📊 **Control y Seguimiento**
- **Presupuesto Estimado**: Cálculo automático del costo total de la lista
- **Seguimiento de Gastos**: Comparación entre presupuesto y gasto real
- **Estado de Compras**: Marcar productos como comprados
- **Notas Personalizadas**: Añadir notas específicas a cada producto

## 🏗️ Arquitectura Técnica

### **Tecnologías Utilizadas**
- **Lenguaje**: Kotlin
- **UI Framework**: Android Views con Material Design Components
- **Base de Datos**: Room (SQLite)
- **Arquitectura**: MVVM (Model-View-ViewModel)
- **Gestión de Dependencias**: Gradle
- **Versión Mínima**: Android 7.0 (API 24)
- **Versión Target**: Android 14 (API 34)

### **Estructura del Proyecto**
```
app/
├── src/main/java/com/quecompramoshoy/app/
│   ├── ui/                     # Actividades y Fragmentos
│   │   └── MainActivity.kt     # Pantalla principal
│   ├── data/
│   │   └── model/             # Modelos de datos
│   │       ├── Producto.kt    # Modelo de producto
│   │       ├── ListaCompras.kt # Modelo de lista
│   │       └── ProductoEnLista.kt # Relación producto-lista
│   └── utils/                 # Utilidades y helpers
├── src/main/res/
│   ├── layout/               # Layouts XML
│   ├── values/              # Recursos (colores, strings, estilos)
│   └── drawable/            # Iconos y recursos gráficos
└── build.gradle             # Configuración de dependencias
```

## 🎨 Diseño y UX

### **Paleta de Colores**
- **Primario**: Verde Fresco (#4CAF50) - Representa frescura y alimentación
- **Secundario**: Naranja Cálido (#FF9800) - Complementario y energético
- **Accent**: Teal (#03DAC5) - Para elementos destacados
- **Categorías**: Colores específicos para cada categoría de productos

### **Principios de Diseño**
- **Material Design**: Siguiendo las guías de Google para Android
- **Accesibilidad**: Contraste adecuado y navegación intuitiva
- **Responsive**: Adaptable a diferentes tamaños de pantalla
- **Consistencia Visual**: Elementos uniformes en toda la aplicación

## 📱 Pantallas Principales

### 🏠 **Pantalla Principal**
- **Tarjeta de Bienvenida**: Saludo personalizado al usuario
- **Acciones Rápidas**: Grid 2x2 con acciones principales
  - Nueva Lista
  - Ver Listas
  - Añadir Producto
  - Buscar Tiendas
- **Listas Recientes**: Vista previa de listas activas
- **FAB**: Botón flotante para crear lista rápida

### 📝 **Gestión de Listas** (Próximamente)
- Crear nuevas listas de compras
- Editar listas existentes
- Marcar listas como completadas
- Eliminar listas no deseadas

### 🛍️ **Catálogo de Productos** (Próximamente)
- Explorar productos por categorías
- Añadir nuevos productos personalizados
- Editar información de productos
- Gestionar precios y descripciones

## 🚀 Instalación y Configuración

### **Requisitos Previos**
- Android Studio Arctic Fox o superior
- JDK 8 o superior
- Android SDK API 24+
- Gradle 8.0+

### **Pasos de Instalación**
1. **Clonar el repositorio**:
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   cd QueCompramosHoy
   ```

2. **Abrir en Android Studio**:
   - File → Open → Seleccionar carpeta del proyecto

3. **Sincronizar dependencias**:
   ```bash
   ./gradlew sync
   ```

4. **Compilar el proyecto**:
   ```bash
   ./gradlew assembleDebug
   ```

5. **Ejecutar en dispositivo/emulador**:
   ```bash
   ./gradlew installDebug
   ```

## 🔧 Configuración de Desarrollo

### **Dependencias Principales**
```gradle
// UI Components
implementation 'com.google.android.material:material:1.10.0'
implementation 'androidx.constraintlayout:constraintlayout:2.1.4'

// Architecture Components
implementation 'androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0'
implementation 'androidx.navigation:navigation-fragment-ktx:2.7.4'

// Database
implementation 'androidx.room:room-runtime:2.6.0'
implementation 'androidx.room:room-ktx:2.6.0'
kapt 'androidx.room:room-compiler:2.6.0'

// Network (Future use)
implementation 'com.squareup.retrofit2:retrofit:2.9.0'
implementation 'com.github.bumptech.glide:glide:4.16.0'
```

### **Configuración de Build**
- **Compile SDK**: 34
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Kotlin Version**: 1.9.10
- **Gradle Version**: 8.1.2

## 🎯 Roadmap de Desarrollo

### **Fase 1: Funcionalidad Base** ✅
- [x] Configuración inicial del proyecto
- [x] Modelos de datos básicos
- [x] Pantalla principal con navegación
- [x] Estructura de UI con Material Design

### **Fase 2: Gestión de Listas** (En Desarrollo)
- [ ] Crear y editar listas de compras
- [ ] Añadir productos a listas
- [ ] Marcar productos como comprados
- [ ] Eliminar productos de listas

### **Fase 3: Base de Datos** (Próximamente)
- [ ] Implementar Room Database
- [ ] DAOs para operaciones CRUD
- [ ] Repository pattern
- [ ] ViewModels con LiveData

### **Fase 4: Funcionalidades Avanzadas** (Futuro)
- [ ] Búsqueda de tiendas cercanas
- [ ] Comparación de precios
- [ ] Sincronización en la nube
- [ ] Notificaciones y recordatorios
- [ ] Modo oscuro
- [ ] Exportar/Importar listas

## 🧪 Testing

### **Tipos de Testing Planificados**
- **Unit Tests**: Lógica de negocio y modelos
- **Integration Tests**: Base de datos y repositorios
- **UI Tests**: Navegación y interacciones de usuario
- **Instrumentation Tests**: Funcionalidad en dispositivos reales

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## 👥 Contribuciones

Las contribuciones son bienvenidas. Por favor:
1. Fork el proyecto
2. Crear una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abrir un Pull Request

## 📞 Contacto

**Desarrollador**: [Tu Nombre]
**Email**: [tu.email@ejemplo.com]
**Proyecto**: [https://github.com/usuario/QueCompramosHoy](https://github.com/usuario/QueCompramosHoy)

---

## 🎉 Estado del Proyecto

**Versión Actual**: 1.0.0-alpha
**Estado**: En Desarrollo Activo
**Última Actualización**: Agosto 2025

### **Próximos Pasos**
1. Implementar base de datos Room
2. Crear pantallas de gestión de listas
3. Añadir funcionalidad CRUD completa
4. Implementar navegación entre pantallas
5. Testing y optimización

¡Gracias por tu interés en **¿Qué Compramos Hoy?**! 🛒✨
