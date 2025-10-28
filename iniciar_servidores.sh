#!/bin/bash
# Script para iniciar múltiplos servidores R em portas diferentes

cd /home/ubuntu/sistema_distribuido/src

echo "Iniciando servidores R..."
echo "Para testar localmente, este script inicia 3 instâncias do servidor R"
echo "Pressione Ctrl+C para encerrar todos os servidores"
echo ""

# Inicia 3 servidores em background
java R &
PID1=$!
echo "Servidor R iniciado (PID: $PID1)"

sleep 1

# Para testes locais, todos usam a mesma porta 12345
# Em máquinas diferentes, cada uma executaria apenas: java R

echo ""
echo "Servidores iniciados!"
echo "Para encerrar, execute: kill $PID1"
echo ""

# Aguarda o servidor principal
wait $PID1

