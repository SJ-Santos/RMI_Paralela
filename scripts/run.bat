@echo off
setlocal enabledelayedexpansion

echo ======= Matando processos Java antigos =======
taskkill /F /IM java.exe >nul 2>&1
taskkill /F /IM javaw.exe >nul 2>&1
timeout /t 2 >nul

echo ======= Limpando pastas =======
if exist out rmdir /S /Q out
if exist logs rmdir /S /Q logs
mkdir out
mkdir logs

echo ======= Compilando =======
javac -d out src/cliente/*.java src/servidor/*.java
if %errorlevel% neq 0 (
    echo ERRO NA COMPILACAO!
    pause
    exit /b
)

echo ======= Iniciando rmiregistry =======
start "" /B rmiregistry -J-Djava.class.path=out 1099
timeout /t 2 >nul

echo ======= Iniciando Servidor =======
start "" /B cmd /c "java -cp out servidor.Servidor > logs/server.log 2>&1"
echo Servidor iniciado.
timeout /t 3 >nul

echo ======= Executando Benchmark =======
java -cp out cliente.Benchmark

echo ======= Encerrando Servidor e Registry =======
taskkill /F /IM java.exe >nul 2>&1
taskkill /F /IM javaw.exe >nul 2>&1
taskkill /F /IM rmiregistry.exe >nul 2>&1

echo ======= Gerando grafico =======
python scripts/plot.py

echo ======= Finalizado =======
pause