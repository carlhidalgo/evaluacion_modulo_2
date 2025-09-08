@echo off
echo 🧪 Ejecutando tests de JUnit 5...

REM Establecer classpath completo
set JUNIT_CLASSPATH=lib\junit-jupiter-api-5.10.2.jar;lib\junit-jupiter-engine-5.10.2.jar;lib\junit-platform-commons-1.10.2.jar;junit-platform-console-standalone-1.10.2.jar;bin

echo 🔍 Ejecutando todos los tests...
java -jar junit-platform-console-standalone-1.10.2.jar execute --scan-classpath --classpath bin

if %ERRORLEVEL% NEQ 0 (
    echo ❌ Algunos tests fallaron
    pause
    exit /b 1
)

echo ✅ Todos los tests pasaron exitosamente!
echo 📊 Ejecución de tests completa
pause
