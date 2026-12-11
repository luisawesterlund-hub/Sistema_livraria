import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Livro {
    public static void menu(Connection conexao, Scanner entrada) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MENU DE LIVROS ---");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Atualizar livro");
            System.out.println("4 - Excluir livro");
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

    //Cadastro de livro
    public static void cadastrar(Connection conexao, Scanner entrada) {
        try {
            System.out.print("Titulo: ");
            String titulo = entrada.nextLine();
            System.out.print("Codigo do autor: ");
            int idAutor = Integer.parseInt(entrada.nextLine());
            System.out.print("Genero: ");
            String genero = entrada.nextLine();
            System.out.print("Preco: ");
            double preco = Double.parseDouble(entrada.nextLine().replace(",", "."));
            System.out.print("Quantidade em estoque: ");
            int estoque = Integer.parseInt(entrada.nextLine());

            int id = proximoId(conexao);
            String sql = "INSERT INTO trabalho_final.livros "
                       + "(id_livro, id_autor, titulo, genero, preco, qt_estoque) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setInt(1, id);
            comando.setInt(2, idAutor);
            comando.setString(3, titulo);
            comando.setString(4, genero);
            comando.setDouble(5, preco);
            comando.setInt(6, estoque);
            comando.executeUpdate();
            comando.close();
            System.out.println("Livro cadastrado com sucesso!");
        } catch (Exception erro) {
            System.out.println("Erro ao cadastrar livro. Confira o codigo do autor.");
            System.out.println(erro.getMessage());
        }
    }

    //Listagem de livros junto com o nome dos autores
    public static void listar(Connection conexao) {
        try {
            String sql = "SELECT livros.id_livro, livros.titulo, autores.nome, "
                       + "livros.genero, livros.preco, livros.qt_estoque "
                       + "FROM trabalho_final.livros "
                       + "INNER JOIN trabalho_final.autores "
                       + "ON livros.id_autor = autores.id_autor "
                       + "ORDER BY livros.id_livro";
            PreparedStatement comando = conexao.prepareStatement(sql);
            ResultSet resultado = comando.executeQuery();
            System.out.println("\n--- LIVROS CADASTRADOS ---");
            while (resultado.next()) {
                System.out.println("Codigo: " + resultado.getInt("id_livro"));
                System.out.println("Titulo: " + resultado.getString("titulo"));
                System.out.println("Autor: " + resultado.getString("nome"));
                System.out.println("Genero: " + resultado.getString("genero"));
                System.out.println("Preco: R$ " + resultado.getDouble("preco"));
                System.out.println("Estoque: " + resultado.getInt("qt_estoque"));
                System.out.println("---------------------------");
            }
            resultado.close();
            comando.close();
        } catch (Exception erro) {
            System.out.println("Erro ao listar livros: " + erro.getMessage());
        }
    }

    //Atualizacao de preco e quantidade
    public static void atualizar(Connection conexao, Scanner entrada) {
        try {
            System.out.print("Codigo do livro: ");
            int id = Integer.parseInt(entrada.nextLine());
            System.out.print("Novo preco: ");
            double preco = Double.parseDouble(entrada.nextLine().replace(",", "."));
            System.out.print("Nova quantidade em estoque: ");
            int estoque = Integer.parseInt(entrada.nextLine());

            String sql = "UPDATE trabalho_final.livros "
                       + "SET preco = ?, qt_estoque = ? WHERE id_livro = ?";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setDouble(1, preco);
            comando.setInt(2, estoque);
            comando.setInt(3, id);
            int linhas = comando.executeUpdate();
            comando.close();

            if (linhas > 0) System.out.println("Livro atualizado com sucesso!");
            else System.out.println("Livro nao encontrado.");
        } catch (Exception erro) {
            System.out.println("Erro ao atualizar livro: " + erro.getMessage());
        }
    }

    //Exclui um livro
    public static void excluir(Connection conexao, Scanner entrada) {
        try {
            System.out.print("Codigo do livro: ");
            int id = Integer.parseInt(entrada.nextLine());
            String sql = "DELETE FROM trabalho_final.livros WHERE id_livro = ?";
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setInt(1, id);
            int linhas = comando.executeUpdate();
            comando.close();

            if (linhas > 0) System.out.println("Livro excluido com sucesso!");
            else System.out.println("Livro nao encontrado.");
        } catch (Exception erro) {
            System.out.println("Nao foi possivel excluir. O livro pode estar em uma venda.");
        }
    }

    //Calcula o proximo ID disponivel
    private static int proximoId(Connection conexao) throws Exception {
        String sql = "SELECT COALESCE(MAX(id_livro), 0) + 1 "
                   + "FROM trabalho_final.livros";
        PreparedStatement comando = conexao.prepareStatement(sql);
        ResultSet resultado = comando.executeQuery();
        resultado.next();
        int id = resultado.getInt(1);
        resultado.close();
        comando.close();
        return id;
    }
}
