package model;

public class TarefaPrioritaria extends Tarefa{

    private int prioridade;


    public TarefaPrioritaria(int id, String titulo, String descricao, int prioridade) {
        super(id, titulo, descricao); this.prioridade = prioridade;
    }

    public int getPrioridade() {
        return prioridade;
    }

    @Override
    public String toString() {
        return super.toString() + " | Prioridade: " + prioridade;
    }
}