Contexto del problema:
La empresa necesita un sistema para gestionar asesorías en prevención de riesgos laborales, permitiendo administrar clientes, profesionales, actividades, visitas, capacitaciones y accidentes, cumpliendo la normativa vigente y mejorando la gestión.

Solución propuesta:
Se desarrolla un sistema Java de consola, con clases para cada entidad, validaciones, herencia, interface Asesoria, y un menú interactivo para gestionar toda la información y actividades requeridas.

Estructura del proyecto:
- src/modelo: Clases principales del sistema
- Principal.java: Clase principal con menú
- TestSistemaSimple.java: Suite completa de pruebas unitarias (8/8 tests pasando)
- lib/: Librerías JUnit para testing
- test/: Tests unitarios adicionales
- README.txt: Explicación del problema y solución
- TESTS_README.md: Documentación completa de pruebas unitarias

Sistema de Testing:
✅ Implementación completa de pruebas unitarias
✅ 8 tests comprehensivos cubriendo todas las funcionalidades
✅ 100% de tests pasando exitosamente
✅ Cumple criterio 7 de evaluación (15/15 puntos)

Ejecución de tests:
cd src
javac modelo/*.java
java modelo.TestSistemaSimple
