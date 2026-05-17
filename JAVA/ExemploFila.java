import java.util.LinkedList;
import java.util.Queue;

public class ExemploFila {
    public static void main(String[] args) {
        // Criando uma fila de Strings
        Queue<String> filaBanco = new LinkedList<>();
        Leitura leitura = new Leitura();

        //Loop de Menu
        int opc = 5;
        while (opc != 0) {
            System.out.println("------------------------------");
            System.out.println("1 - Cadastrar cliente\n2 - Mostrar Fila\n3 - Atender proximo\n4 - Visualizar proximo\n5 - Limpar fila\n0 - SAIR\n");
            opc = Integer.parseInt(leitura.entDados("Selecione: "));
            switch (opc) {
                case 1: //adiciona cliente
                    String cliente = leitura.entDados("Digite o nome do cliente: ");
                    cadastraFila(filaBanco, cliente);
                    break;
                case 2:// mostra fila
                    mostraFila(filaBanco);
                    break;
                case 3: // atende/remove cliente
                    atendeCliente(filaBanco);
                    break;
                case 4:// visualisa o proximo cliente
                    proximoCliente(filaBanco);
                    break;
                case 5:// limpa a fila
                    limpaFila(filaBanco);
                    break;
                case 0:// sai do programa
                    System.out.println("Encerrando o programa...");
                    break;
                default:// opcao invalida
                    System.out.println("Opção inválida. Tente novamente.");
            }

        }
    }

    //============================================================================
    //Metodos para usar a FILA

    public static void cadastraFila(Queue<String> filaBanco, String cliente) {
        filaBanco.add(cliente);
    }

    public static void atendeCliente(Queue<String> filaBanco) {
        String prox = filaBanco.poll();
        System.out.println("------------------------------");
        System.out.println("O cliente [" + prox + "] foi atendido.");
    }

    public static void mostraFila(Queue<String> filaBanco) {
        System.out.println("------------------------------");
        System.out.println("Fila atual: " + filaBanco);
    }

    public static void limpaFila(Queue<String> filaBanco) {
        System.out.println("------------------------------");
        filaBanco.clear();
        System.out.println("Fila limpa.");
    }

    public static void proximoCliente(Queue<String> filaBanco) {
        String prox = filaBanco.peek();
        System.out.println("------------------------------");
        System.out.println("O proximo cliente sera [" + prox + "].");
    }
}