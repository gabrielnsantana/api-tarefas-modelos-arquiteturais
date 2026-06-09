@ExceptionHandler(TarefaNotFoundException.class)
public ResponseEntity<Map<String, String>> handleTarefaNotFound(TarefaNotFoundException ex) {
    Map<String, String> errorResponse = new HashMap<>();
    errorResponse.put("error", "Recurso Não Encontrado");
    errorResponse.put("message", ex.getMessage());
    
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
}