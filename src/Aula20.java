public class Aula20 {
    public static void main(String[] args) {
        /*
        Nivelamento: Álgebra Relacional e SQL

        Operações básicas da álgebra relacional • Restrição
    • Projeção
    • Produto cartesiano 
    • Junção (produto cartesiano + restrição de chaves correspondentes)

    Operação "produto cartesiano":SELECT *
                                FROM PRODUCT, CATEGORY
        Operação Junção:
    SELECT *
    FROM PRODUCT, CATEGORY
    WHERE
    PRODUCT.CATEGORY_ID = CATEGORY.ID

    SELECT *
    FROM PRODUCT
    INNER JOIN CATEGORY catON PRODUCT.CATEGORY_ID = cat.ID

        Operação Restrição:
    SELECT *
    FROM PRODUCT
    INNER JOIN CATEGORY cat ON PRODUCT.CATEGORY_ID = cat.ID
    WHERE CATEGORY.NAME = 'Computers'

        Operação Projeção
    SELECT PRODUCT.*, CATEGORY.NAME
    FROM PRODUCT
    INNER JOIN CATEGORY cat ON PRODUCT.CATEGORY_ID = cat.ID
    WHERE CATEGORY.NAME = 'Computers'

    teste 1

    teste 2

    Preparação do primeiro projeto no Eclipse
Código fonte: https://github.com/acenelio/jdbc1
Checklist:
 Usando o MySQL Workbench, crie uma base de dados chamada "coursejdbc"
 Baixar o MySQL Java Connector
 Caso ainda não exista, criar uma User Library contendo o arquivo .jar do driver do MySQL
o Window -> Preferences -> Java -> Build path -> User Libraries
o Dê o nome da User Library de MySQLConnector
o Add external JARs -> (localize o arquivo jar)
 Criar um novo Java Project
o Acrescentar a User Library MySQLConnector ao projeto
 Na pasta raiz do projeto, criar um arquivo "db.properties" contendo os dados de conexão:
user=developer
password=1234567
dburl=jdbc:mysql://localhost:3306/coursejdbc
useSSL=false
 No pacote "db", criar uma exceção personalizada DbException
 No pacote "db", criar uma classe DB com métodos estáticos auxiliares
o Obter e fechar uma conexão com o banco

Demo: recuperar dados
Script SQL: material de apoio ou https://github.com/acenelio/demo-dao-jdbc/blob/master/database.sql
Código fonte: https://github.com/acenelio/jdbc2
API:
 Statement
 ResultSet
o first() [move para posição 1, se houver]
o beforeFirst() [move para posição 0]
o next() [move para o próximo, retorna false se já estiver no último]
o absolute(int) [move para a posição dada, lembrando que dados reais começam em 1]
Checklist:
 Usar o script SQL para criar a base de dados "coursejdbc"
 Fazer um pequeno programa para recuperar os departamentos
 Na classe DB, criar métodos auxiliares estáticos para fechar ResultSet e Statement

Demo: inserir dados
Código fonte: https://github.com/acenelio/jdbc3
API:
 PreparedStatement
 executeUpdate
 Statement.RETURN_GENERATED_KEYS
 getGeneratedKeys
Checklist:
 Inserção simples com preparedStatement
 Inserção com recuperação de Id
Demo: atualizar dados
Código fonte: https://github.com/acenelio/jdbc4
Demo: deletar dados
Código fonte: https://github.com/acenelio/jdbc5
Checklist:
 Criar DbIntegrityException
 Tratar a exceção de integridade referencial
Demo: transações
Referências: https://www.ibm.com/support/knowledgecenter/en/SSGMCP_5.4.0/product-overview/acid.html
Código fonte: https://github.com/acenelio/jdbc6
API:
 setAutoCommit(false)
 commit()
 rollback()

Padrão de projeto DAO (Data Access Object)
Referências:
https://www.devmedia.com.br/dao-pattern-persistencia-de-dados-utilizando-o-padrao-dao/30999
https://www.oracle.com/technetwork/java/dataaccessobject-138824.html
Ideia geral do padrão DAO:
 Para cada entidade, haverá um objeto responsável por fazer acesso a dados relacionado a esta
entidade. Por exemplo:
o Cliente: ClienteDao
o Produto: ProdutoDao
o Pedido: PedidoDao
 Cada DAO será definido por uma interface.
 A injeção de dependência pode ser feita por meio do padrão de projeto Factory
         */
    }
}
