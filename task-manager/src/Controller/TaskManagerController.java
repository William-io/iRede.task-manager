package Controller;

import exceptions.TarefaNaoEncontradaException;
import model.Tarefa;

import java.util.ArrayList;

public class TaskManagerController {
    private ArrayList<Tarefa> tarefas;

    public TaskManagerController() {
        tarefas = new ArrayList<>();
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public void listarTarefa() {
        if (tarefas.isEmpty())
            System.out.println("Nenhuma tarefa foi adicionada!");

        for (Tarefa tarefa : tarefas) {
            System.out.println(tarefa);
        }
    }

    public void concluirTarefa(int id) throws TarefaNaoEncontradaException {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId() == id) {
                tarefa.concluir();
                System.out.println("Tarefa concluída: " + tarefa);
                return;
            }
        }
        throw new TarefaNaoEncontradaException("Tarefa com ID " + id + " não encontrada.");
    }

    public void removerTarefa(int id) throws TarefaNaoEncontradaException {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId() == id) {
                tarefas.remove(tarefa);
                System.out.println("Tarefa removida: " + tarefa);
                return;
            }
        }
        throw new TarefaNaoEncontradaException(
                "Tarefa com ID " + id + " não encontrada."
        );
    }
}
