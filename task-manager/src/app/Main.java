import java.util.Scanner;

import Controller.TaskManagerController;
import exceptions.TarefaNaoEncontradaException;
import model.Tarefa;

void main() {

    Scanner sc = new Scanner(System.in);
    TaskManagerController taskManagerController = new TaskManagerController();

    int opcao;
    int inicioId = 1;

    do {
        System.out.println("\n===== GERENCIADOR DE TAREFAS =====");
        System.out.println("1. Criar nova tarefa");
        System.out.println("2. Listar tarefas");
        System.out.println("3. Marcar tarefa como concluída");
        System.out.println("4. Remover tarefa");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");

        try {
            opcao = Integer.parseInt(sc.nextLine());
            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    Tarefa tarefa = new Tarefa(inicioId++, titulo, descricao);
                    taskManagerController.adicionarTarefa(tarefa);

                    System.out.println("Tarefa adicionada com sucesso!");
                    break;
                case 2:
                    taskManagerController.listarTarefa();
                    break;
                case 3:
                    System.out.print("Digite o ID da tarefa a ser marcada como concluída: ");
                    int idConcluida = Integer.parseInt(sc.nextLine());

                    taskManagerController.concluirTarefa(idConcluida);

                    System.out.println("Tarefa marcada como concluída!");
                    break;
                case 4:
                    System.out.print("Digite o ID da tarefa para ser removida: ");
                    int idRemovida = Integer.parseInt(sc.nextLine());

                    taskManagerController.removerTarefa(idRemovida);

                    System.out.println("Tarefa removida com sucesso!");
                    break;
                case 5:
                    System.out.println("Finalizando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Por favor, escolha uma opção válida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Digite apenas números!");
            opcao = 0;
        } catch (TarefaNaoEncontradaException e) {
            System.out.println(e.getMessage());
            opcao = 0;
        }

    } while (opcao != 5);
    sc.close();
}