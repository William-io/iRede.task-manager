package model;

public class Tarefa implements ITarefa{

    private int id;
    private String titulo;
    private String descricao;
    private boolean concluido;

    public Tarefa(int id, String titulo, String descricao) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluido = false;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isConcluido() {
        return concluido;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setConcluido(boolean concluido) {
        this.concluido = concluido;
    }

    @Override
    public String toString() {
        String status = concluido ? "Concluída" : "Pendente";
        return "ID: " + id +
                " | Título: " + titulo +
                " | Descrição: " + descricao +
                " | Status: " + status;
    }

    @Override
    public void concluir() {
        this.concluido = true;
    }
}
