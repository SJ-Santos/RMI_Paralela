#!/bin/bash

echo "== Compilando =="
mkdir -p out logs

javac -d out $(find src -name "*.java")

echo "== Iniciando Registry =="
rmiregistry &
sleep 1

echo "== Iniciando Servidor =="
java -cp out servidor.Servidor &
SERVER_PID=$!
sleep 1

echo "== Executando Benchmark =="
java -cp out cliente.Benchmark

echo "== Matando servidor =="
kill $SERVER_PID

echo "== Gerando gráfico =="
python3 scripts/plot.py

echo "Tudo concluído!"
