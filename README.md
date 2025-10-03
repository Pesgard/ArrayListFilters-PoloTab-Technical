# ArrayList Filters - Employee Management App

Una aplicación Android moderna para la gestión de empleados con filtros avanzados, construida con las mejores prácticas de desarrollo móvil.

## 🎯 Características Principales

- **Gestión Completa de Empleados**: CRUD (Crear, Leer, Actualizar, Eliminar)
- **Filtros Avanzados**: 
  - Búsqueda por nombre
  - Filtro por puesto de trabajo
  - Rango de edad
  - Rango de salario
- **UI Moderna y Elegante**: Tema oscuro con acentos naranja
- **Arquitectura MVVM**: Separación clara de responsabilidades
- **Material Design 3**: Componentes modernos de Material You

## 🏗️ Arquitectura

### MVVM (Model-View-ViewModel)

```
app/
├── employee/
│   ├── data/
│   │   ├── model/          # Modelos de datos
│   │   └── repository/     # Capa de datos
│   ├── viewModel/          # Lógica de negocio
│   └── ui/
│       ├── components/     # Componentes reutilizables
│       └── screen/         # Pantallas de la app
├── nav/                    # Navegación
└── ui/theme/              # Tema y estilos
```

## 🎨 Diseño

### Paleta de Colores
- **Acento Principal**: `#FF6A00` (Naranja brillante)
- **Fondo**: `#000000` (Negro puro)
- **Gradiente Café**: `#3B2C24` → `#1C1C1C`
- **Tarjetas**: Degradados horizontales/verticales
- **Texto Primario**: Blanco
- **Texto Secundario**: `#A5A5A5`

### Patrón de Fondo "Liquid Cheese"
- 🌊 6 capas de ondas orgánicas superpuestas
- 🎨 Degradados cálidos marrón → negro
- ✨ Patrón de puntos sutil en tablero
- 💎 Renderizado con Canvas nativo (performance óptimo)

### Componentes Clave

1. **BackgroundPattern**: Patrón de fondo orgánico tipo "liquid-cheese"
   - 6 capas de ondas con curvas Bézier
   - Degradados sutiles con transparencia
   - Patrón de puntos decorativo
   - Performance optimizado con Canvas

2. **EmployeeItemCard**: Tarjeta con degradado horizontal
   - Avatar circular con icono naranja
   - Información estructurada
   - Botones de acción (Editar/Eliminar)
   - Fondo: degradado marrón → negro

3. **EmployeeFilters**: Panel expandible con degradado vertical
   - Búsqueda por nombre
   - Chips de selección para puestos
   - Rangos numéricos para edad y salario
   - Animaciones suaves de expansión

4. **EmployeeFormScreen**: Formulario elegante
   - Card con degradado vertical
   - Validación en tiempo real
   - Feedback visual del estado
   - TopBar con navegación

## 📱 Pantallas

### Lista de Empleados
- Visualización de todos los empleados
- Contador de resultados
- Filtros colapsables
- FAB para agregar nuevos empleados
- Estado vacío informativo

### Formulario de Empleado
- Campos validados
- Mensajes de error claros
- Botones de acción accesibles

## 🔧 Tecnologías Utilizadas

- **Kotlin**: Lenguaje principal
- **Jetpack Compose**: UI declarativa
- **Material 3**: Sistema de diseño
- **Navigation Compose**: Navegación entre pantallas
- **StateFlow**: Gestión de estado reactiva
- **ViewModel**: Gestión del ciclo de vida

## 📊 Gestión de Estado

### ViewModel
```kotlin
class EmployeeViewModel {
    private val _employees = MutableStateFlow<List<Employee>>(emptyList())
    val employees: StateFlow<List<Employee>> = _employees
    
    private val _filteredEmployees = MutableStateFlow<List<Employee>>(emptyList())
    val filteredEmployees: StateFlow<List<Employee>> = _filteredEmployees
}
```

### Operaciones de Filtrado
- `filterByName(name: String)`: Búsqueda parcial case-insensitive
- `filterByPosition(position: String)`: Filtro exacto de puesto
- `filterByAgeRange(minAge: Int, maxAge: Int)`: Rango inclusivo
- `filterBySalaryRange(minSalary: Double, maxSalary: Double)`: Rango inclusivo
- `resetFilters()`: Restaurar vista completa

## 🎯 Mejores Prácticas Implementadas

### 1. **Arquitectura Limpia**
- Separación de capas (Data, Domain, Presentation)
- Principio de responsabilidad única
- Inyección de dependencias manual (preparado para Hilt)

### 2. **Código Legible**
- Nombres descriptivos
- Documentación KDoc
- Funciones pequeñas y enfocadas

### 3. **UI/UX**
- Feedback visual inmediato
- Animaciones suaves
- Estados de carga y error
- Accesibilidad (Content Descriptions)

### 4. **Performance**
- LazyColumn para listas largas
- State hoisting apropiado
- Recomposiciones optimizadas

### 5. **Mantenibilidad**
- Componentes reutilizables
- Constantes de tema centralizadas
- Estructura de carpetas clara

## 🚀 Cómo Ejecutar

1. Clona el repositorio
2. Abre el proyecto en Android Studio
3. Sincroniza Gradle
4. Ejecuta en un emulador o dispositivo físico (API 29+)

## 📝 Datos de Ejemplo

La aplicación incluye 15 empleados de ejemplo con:
- Nombres en español
- Puestos variados (Desarrollador, Gerente, Diseñador, Analista, QA Tester)
- Edades entre 24-45 años
- Salarios entre $36,000 - $110,000 MXN

## 👨‍💻 Autor

**Pedro Esgard**
- Desarrollador Android Senior
- Especializado en Jetpack Compose y arquitecturas modernas

## 📄 Licencia

Este proyecto fue creado con fines de demostración técnica.

---

**Nota**: Este proyecto demuestra conocimientos avanzados en:
- Jetpack Compose
- MVVM Architecture
- Material Design 3
- Kotlin Coroutines & Flow
- Clean Architecture Principles
- Best Practices en Android Development

--- 
**UI PREVIEW*

## Home Dashboard
<img width="825" height="1786" alt="image" src="https://github.com/user-attachments/assets/7460fa08-0902-4ad9-8c3c-3e622d0fbe24" />

---
### Filter
<img width="803" height="1745" alt="image" src="https://github.com/user-attachments/assets/4a25c275-1cfd-41b9-bb5d-9fc057c4e9da" />

## Form

<img width="844" height="1769" alt="image" src="https://github.com/user-attachments/assets/1ce356d7-c31c-4dc1-bad8-8cc52ae064e1" />

## Add Employee
<img width="862" height="1800" alt="image" src="https://github.com/user-attachments/assets/93e738f6-65c0-4c7f-b5b5-5925a642adb3" />




