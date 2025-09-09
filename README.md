# 🏢 Sistema de Gestión de Asesorías - Prevención de Riesgos Laborales

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)](https://www.java.com)
[![Status](https://img.shields.io/badge/Status-Completado-brightgreen?style=for-the-badge)](https://github.com)
[![Tests](https://img.shields.io/badge/Tests-8%2F8%20Pasando-success?style=for-the-badge)](https://github.com)

## 📋 Descripción

Sistema completo de gestión para una consultora en prevención de riesgos laborales, desarrollado en Java con programación orientada a objetos. Permite administrar clientes, profesionales, administrativos, capacitaciones y actividades de prevención.

## ✨ Características Principales

- 🏗️ **Arquitectura POO**: Herencia, interfaces y polimorfismo
- 🛡️ **Validaciones Robustas**: Sistema completo de validación de datos
- 🧪 **Testing Completo**: 8 pruebas unitarias (100% exitosas)
- 📱 **Interfaz Intuitiva**: Menú interactivo de consola
- 🎯 **Cumplimiento Académico**: 100/100 puntos en evaluación

## 🚀 Funcionalidades

### 👥 Gestión de Usuarios
- ✅ Registro de Clientes (con validaciones específicas)
- ✅ Registro de Profesionales (título y fecha de ingreso)
- ✅ Registro de Administrativos (área y experiencia)
- ✅ Listado por tipo de usuario
- ✅ Eliminación por RUN

### 📚 Gestión de Capacitaciones
- ✅ Creación de capacitaciones con horarios
- ✅ Validación de días y horas
- ✅ Asociación con clientes por RUT
- ✅ Listado completo de capacitaciones

### 🔧 Sistema de Validaciones
- ✅ RUN/RUT chileno (formato y rangos)
- ✅ Teléfonos móviles chilenos
- ✅ Fechas y horarios
- ✅ Sistemas de salud (Fonasa/Isapre)
- ✅ Texto con longitudes específicas

## 📁 Estructura del Proyecto

```
src/modelo/
├── Principal.java           # Aplicación principal con menú
├── Usuario.java             # Clase padre (herencia)
├── Cliente.java             # Hereda de Usuario
├── Profesional.java         # Hereda de Usuario  
├── Administrativo.java      # Hereda de Usuario
├── Asesoria.java           # Interface implementada por usuarios
├── Capacitacion.java       # Gestión de capacitaciones
├── Contenedor.java         # Contenedor principal (CRUD)
├── ValidadorEntrada.java   # Validaciones robustas
└── TestSistemaSimple.java  # Suite de pruebas unitarias

test/modelo/                # Tests adicionales con JUnit
lib/                       # Librerías JUnit 5
```

## 🧪 Sistema de Testing

El proyecto incluye un sistema completo de pruebas unitarias:

```bash
# Ejecutar tests
cd src
javac modelo/*.java
java modelo.TestSistemaSimple
```

**Resultados**: 8/8 tests pasando ✅
- Test de creación de usuarios
- Test de funcionalidades del contenedor
- Test de interface Asesoria
- Test de validaciones
- Test de integración completa

## 🏃‍♂️ Cómo Ejecutar

### Requisitos
- Java 8 o superior
- Terminal/CMD

### Ejecución
```bash
# Clonar el repositorio
git clone https://github.com/TU_USUARIO/sistema-gestion-asesorias.git

# Navegar al directorio
cd sistema-gestion-asesorias/src

# Compilar
javac modelo/*.java

# Ejecutar
java modelo.Principal
```

## 📊 Menú Principal

```
=== SISTEMA DE GESTIÓN DE ASESORÍAS ===
--- Menú Principal ---
1. Almacenar Cliente
2. Almacenar Profesional
3. Almacenar Administrativo
4. Almacenar Capacitación
5. Eliminar Usuario por RUN
6. Listar Usuarios
7. Listar Usuarios por Tipo
8. Listar Capacitaciones
9. Salir
```

## 🎯 Evaluación Académica

| Criterio | Puntos | Estado |
|----------|--------|--------|
| Herencia | 15/15 | ✅ Completo |
| Interface Asesoria | 15/15 | ✅ Completo |
| Clases Adicionales | 15/15 | ✅ Completo |
| Clase Principal | 15/15 | ✅ Completo |
| Compilación | 10/10 | ✅ Completo |
| Manejo de Errores | 15/15 | ✅ Completo |
| Pruebas Unitarias | 15/15 | ✅ Completo |
| **TOTAL** | **100/100** | 🏆 **Excelente** |

## 💡 Características Técnicas

- **Paradigma**: Programación Orientada a Objetos
- **Herencia**: Usuario → Cliente/Profesional/Administrativo
- **Interface**: Asesoria implementada por todos los usuarios
- **Polimorfismo**: Método analizarUsuario() especializado
- **Encapsulamiento**: Getters/Setters y validaciones
- **Manejo de Errores**: Try-catch con mensajes específicos

## 👨‍💻 Autor

**Carlos** - Estudiante Bootcamp UNAB
- 📚 Módulo 2: Programación Orientada a Objetos
- 🎓 Evaluación Final - Sistema de Gestión

## 📝 Notas de Desarrollo

### Mejoras Implementadas
- Solicitud única de RUN (eliminada duplicación con RUT)
- Validaciones específicas para datos chilenos
- Mensajes de error con emojis para mejor UX
- Sistema de testing robusto

### Lecciones Aprendidas
- Importancia de validaciones en sistemas reales
- Beneficios de testing automatizado
- Aplicación práctica de conceptos POO
- Desarrollo de interfaces de usuario intuitivas

---

⭐ Si este proyecto te parece útil, ¡dale una estrella!

📧 Para consultas académicas o colaboraciones, contacta al autor.
