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
         */
    }
}
