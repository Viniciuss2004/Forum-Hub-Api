#!/usr/bin/env bash
# Testa a API em execução com os dados de demonstração. Uso: teste-api.sh http://localhost:8080
set -euo pipefail
URL="$1"
JSON='Content-Type: application/json'

verificar() { # descrição, status esperado, argumentos do curl
  local descricao="$1" esperado="$2" recebido
  shift 2
  recebido=$(curl -s -o /dev/null -w '%{http_code}' "$@")
  echo "$descricao: $recebido (esperado $esperado)"
  [ "$recebido" = "$esperado" ]
}

token() {
  curl -sf -H "$JSON" -d "{\"email\":\"$1\",\"senha\":\"forum123\"}" "$URL/login" | sed -E 's/.*"token":"([^"]+)".*/\1/'
}

echo "Aguardando a API..."
curl -s -o /dev/null --retry 40 --retry-delay 3 --retry-all-errors -f "$URL/v3/api-docs"

ANA=$(token ana@forum.dev)
BIA=$(token bia@forum.dev)
TITULO="Teste $(date +%s%N)"

verificar "Listar sem token" 401 "$URL/topicos"
verificar "Listar com token" 200 -H "Authorization: Bearer $ANA" "$URL/topicos"
CURSO=1 # primeiro curso cadastrado pelos dados de demonstração
ID=$(curl -sf -H "$JSON" -H "Authorization: Bearer $ANA" -d "{\"titulo\":\"$TITULO\",\"mensagem\":\"Mensagem\",\"curso_id\":$CURSO}" "$URL/topicos" | sed -E 's/^\{"id":([0-9]+).*/\1/')
echo "Tópico criado: $ID"
verificar "Outro usuário tenta excluir" 403 -X DELETE -H "Authorization: Bearer $BIA" "$URL/topicos/$ID"
verificar "Autor exclui" 204 -X DELETE -H "Authorization: Bearer $ANA" "$URL/topicos/$ID"
echo "Tudo certo!"
