## 🛡️ Tratamento de Erros Avançado (Etapa 2)

A API agora conta com um `RestControllerAdvice` para interceptar requisições inválidas de forma global. 

### Exemplo de Resposta de Erro (400 Bad Request)
Se uma tarefa for enviada sem título ou com menos de 3 caracteres, a API responderá com o status `400` e o seguinte payload descritivo:

```json
{
  "titulo": "O título deve ter entre 3 e 100 caracteres."
}

