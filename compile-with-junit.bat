@echo off
echo 🔨 Compilando sistema con JUnit 5...

REM Crear directorios de salida
if not exist "bin" mkdir bin
if not exist "bin\modelo" mkdir bin\modelo

REM Establecer classpath con las librerías de JUnit
set JUNIT_CLASSPATH=lib\junit-jupiter-api-5.10.2.jar;lib\junit-jupiter-engine-5.10.2.jar;lib\junit-platform-commons-1.10.2.jar;junit-platform-console-standalone-1.10.2.jar

echo 📁 Compilando clases del sistema...
javac -cp "%JUNIT_CLASSPATH%" -d bin src\modelo\*.java

if %ERRORLEVEL% NEQ 0 (
    echo ❌ Error al compilar las clases del sistema
    pause
    exit /b 1
)

echo ✅ Clases del sistema compiladas exitosamente

echo 📁 Compilando tests de JUnit...
javac -cp "bin;%JUNIT_CLASSPATH%" -d bin test\modelo\*.java

if %ERRORLEVEL% NEQ 0 (
    echo ❌ Error al compilar los tests
    pause
    exit /b 1
)

echo ✅ Tests compilados exitosamente
echo 🎉 Compilación completa! Usa run-tests.bat para ejecutar los tests
pause
