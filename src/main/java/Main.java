import java.sql.Connection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        try {
            Connection conexao = Conexao.conectar();
            System.out.println("Conexao com o banco realizada!");
            int opcao = -1;

            while (opcao != 0) {
                System.out.println("\n===== ENTRE PAGINAS =====");
                System.out.println("1 - Clientes");
                System.out.println("2 - Livros");
                System.out.println("0 - Sair");
                System.out.print("Digite a opcao desejada: ");
                opcao = Integer.parseInt(entrada.nextLine());

                if (opcao == 1) {
                    Cliente.menu(conexao, entrada);
                } else if (opcao == 2) {
                    Livro.menu(conexao, entrada);
                } else if (opcao == 0) {
                    System.out.println("Sistema encerrado.");
                } else {
                    System.out.println("Opcao invalida.");
                }
            }
            conexao.close();
            entrada.close();
        } catch (Exception erro) {
            System.out.println("Nao foi possivel conectar ou executar o sistema.");
            System.out.println("Confira a senha, o servidor e o banco de dados.");
            System.out.println("Detalhe: " + erro.getMessage());
        }
    }
}
