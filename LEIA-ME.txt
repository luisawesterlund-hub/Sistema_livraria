ENTRE PAGINAS - PROJETO JAVA ORGANIZADO

ARQUIVOS:
- Main.java: menu principal.
- Conexao.java: conexao com PostgreSQL.
- Cliente.java: CRUD completo de clientes.
- Livro.java: CRUD completo de livros.
- pom.xml: driver JDBC do PostgreSQL.

Antes de executar:
1. Abra Conexao.java.
2. Troque COLOQUE_SUA_SENHA pela senha do PostgreSQL.
3. Confira servidor, porta, banco e usuario.
4. Abra a pasta inteira no VS Code.
5. Aguarde o Maven carregar o driver.
6. Abra Main.java e clique em Run Java.

Dados de conexao conforme informacoes fornecidas:
Servidor: projetos.farroupilha.ifrs.edu.br
Porta: 35015
Banco: aluno11
Usuario: aluno11
Schema: trabalho_final

Campos esperados:
clientes(id_cliente, nome, telefone, email)
livros(id_livro, id_autor, titulo, genero, preco, qt_estoque)
autores(id_autor, nome, nacionalidade)

A chave estrangeira de livros deve relacionar livros.id_autor com autores.id_autor.
Os IDs sao calculados pelo maior ID existente + 1.
