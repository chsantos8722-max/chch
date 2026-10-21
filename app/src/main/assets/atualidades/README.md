# Pasta de Questões - Atualidades (Segurança Pública)

# Como Adicionar Questões Nesta Pasta

Para adicionar novas questões nesta disciplina, basta criar um novo arquivo `.json` nesta pasta ou editar o arquivo de questões existente.

### Formato Padrão do JSON:
```json
[
  {
    "id": 1,
    "tema": "Título do Assunto / Tópico do Edital",
    "enunciado": "Texto do enunciado da questão...",
    "alternativas": {
      "A": "Primeira alternativa",
      "B": "Segunda alternativa",
      "C": "Terceira alternativa",
      "D": "Quarta alternativa",
      "E": "Quinta alternativa (opcional)"
    },
    "resposta": "A",
    "resposta_correta": "A",
    "fundamentacao_correta": "Explicação completa e fundamentação jurídica do gabarito correto.",
    "fundamentacao_erradas": {
      "B": "Explicação do erro da alternativa B",
      "C": "Explicação do erro da alternativa C",
      "D": "Explicação do erro da alternativa D",
      "E": "Explicação do erro da alternativa E"
    }
  }
]
```

### Dicas:
- Você pode nomear o arquivo como quiser (ex: `lote1.json`, `simulado_2026.json`, `questoes.json`).
- O aplicativo faz a leitura e inclusão de qualquer arquivo `.json` adicionado nesta pasta!
