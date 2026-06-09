@PutMapping("/{id}")
public ResponseEntity<Tarefa> updateTarefa(@PathVariable Long id, @RequestBody @Valid TarefaRequest data) {
    Tarefa tarefa = this.repository.findById(id)
            .orElseThrow(() -> new TarefaNotFoundException(id)); // Lança a exceção se não achar

    tarefa.setTitulo(data.titulo());
    tarefa.setDescricao(data.descricao());
    
    Tarefa tarefaSalva = this.repository.save(tarefa);
    return ResponseEntity.ok(tarefaSalva);
}