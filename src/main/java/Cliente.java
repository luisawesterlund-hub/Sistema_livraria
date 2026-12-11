import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Cliente {
    public static void menu(Connection conexao, Scanner entrada) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MENU DE CLIENTES ---");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Atualizar cliente");
            System.out.println("4 - Excluir cliente");
            System.out.println("0 - Voltar");
            System.out.print("Digite a opcao desejada: ");
            opcao = Integer.parseInt(entrada.nextLine());

            if (opcao == 1) cadastrar(conexao, entrada);
            else if (opcao == 2) listar(conexao);
            else if (opcao == 3) atualizar(conexao, entrada);
            else if (opcao == 4) excluir(conexao, entrada);
            else if (opcao != 0) System.out.println("Opcao invalida.");
        }
    }

    //Cadastro de cliente
    public static void cadastrar(Connection conexao, Scanner entrada) {
        try {
            System.out.print("Nome: ");
            String nome = entrada.nextLine();
            System.out.print("Telefone: ");
            String telefone = entrada.nextLine();
            System.out.print("Email: ");
            String email = entrada.nextLine();

            int id = proximoId(conexao);
            String sql = "INSERT INTO trabalho_final.clientes "
                       + "(id_cliente, nome, telefone, email) VALUES (?, ?, ?, ?)";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setInt(1, id);
            comando.setString(2, nome);
            comando.setString(3, telefone);
            comando.setString(4, email);
            comando.executeUpdate();
            comando.close();
            System.out.println("Cliente cadastrado com sucesso!");
        } catch (Exception erro) {
            System.out.println("Erro ao cadastrar cliente: " + erro.getMessage());
        }
    }
    //Listagem dos clientes
    public static void listar(Connection conexao) {
        try {
            String sql = "SELECT * FROM trabalho_final.clientes ORDER BY id_cliente";
            PreparedStatement comando = conexao.prepareStatement(sql);
            ResultSet resultado = comando.executeQuery();
            System.out.println("\n--- CLIENTES CADASTRADOS ---");
            while (resultado.next()) {
                System.out.println("Codigo: " + resultado.getInt("id_cliente"));
                System.out.println("Nome: " + resultado.getString("nome"));
                System.out.println("Telefone: " + resultado.getString("telefone"));
                System.out.println("Email: " + resultado.getString("email"));
                System.out.println("---------------------------");
            }
            resultado.close();
            comando.close();
        } catch (Exception erro) {
            System.out.println("Erro ao listar clientes: " + erro.getMessage());
        }
    }
    //Atualizaçao de telefone e email
    public static void atualizar(Connection conexao, Scanner entrada) {
        try {
            System.out.print("Codigo do cliente: ");
            int id = Integer.parseInt(entrada.nextLine());
            System.out.print("Novo telefone: ");
            String telefone = entrada.nextLine();
            System.out.print("Novo email: ");
            String email = entrada.nextLine();

            String sql = "UPDATE trabalho_final.clientes "
                       + "SET telefone = ?, email = ? WHERE id_cliente = ?";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setString(1, telefone);
            comando.setString(2, email);
            comando.setInt(3, id);
            int linhas = comando.executeUpdate();
            comando.close();

            if (linhas > 0) System.out.println("Cliente atualizado com sucesso!");
            else System.out.println("Cliente nao encontrado.");
        } catch (Exception erro) {
            System.out.println("Erro ao atualizar cliente: " + erro.getMessage());
        }
    }

    //Exclui um cliente
    public static void excluir(Connection conexao, Scanner entrada) {
        try {
            System.out.print("Codigo do cliente: ");
            int id = Integer.parseInt(entrada.nextLine());
            String sql = "DELETE FROM trabalho_final.clientes WHERE id_cliente = ?";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setInt(1, id);
            int linhas = comando.executeUpdate();
            comando.close();

            if (linhas > 0) System.out.println("Cliente excluido com sucesso!");
            else System.out.println("Cliente nao encontrado.");
        } catch (Exception erro) {
            System.out.println("Nao foi possivel excluir. O cliente pode possuir vendas.");
        }
    }

    //Calcula o proximo ID disponivel
    private static int proximoId(Connection conexao) throws Exception {
        String sql = "SELECT COALESCE(MAX(id_cliente), 0) + 1 "
                   + "FROM trabalho_final.clientes";
        PreparedStatement comando = conexao.prepareStatement(sql);
        ResultSet resultado = comando.executeQuery();
        resultado.next();
        int id = resultado.getInt(1);
        resultado.close();
        comando.close();
        return id;
    }
}
