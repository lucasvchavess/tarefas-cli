import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int tarefa;

        ArrayList<String> tarefas = new ArrayList<>();

        do {
            System.out.println("=== MINHAS TAREFAS ===");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            tarefa = sc.nextInt();

            switch (tarefa) {
                case 1:
                    adicionarTarefa(tarefas, sc);
                    break;

                case 2:
                    listarTarefas(tarefas);
                    break;

                case 0:
                    System.out.println("Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida");
                    break;
            }

        } while (tarefa != 0);
    }

    static void adicionarTarefa(ArrayList<String> tarefas, Scanner sc) {
        System.out.print("Descrição: ");
        sc.nextLine();
        String descricao = sc.nextLine();
        tarefas.add(descricao);
        System.out.println("Tarefa adicionada!");
    }

    static void listarTarefas(ArrayList<String> tarefas) {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");

        } else {
            for (int i = 0; i < tarefas.size(); i++) {
                System.out.println((i + 1) + ". " + tarefas.get(i));
            }
        }
    }

}