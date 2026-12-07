public class Aula18 {
    public static void main(String[] args) {
        /* PROGRAMAÇÃO FUNCIONAL E EXPRESSOES LAMBDA

        Problema
        • Suponha uma classe Product com os atributos name e price.
        • Podemos implementar a comparação de produtos por meio da
        implementação da interface Comparable<Product>
        • Entretanto, desta forma nossa classe não fica fechada para
        alteração: se o critério de comparação mudar, precisaremos
        alterar a classe Product.
        • Podemos então usar o default method "sort" da interface List:
        default void sort(Comparator<? super E> c)

        Programação funcional e cálculo lambda

        Paradigmas de programação
        • Imperativo (C, Pascal, Fortran, Cobol)
        • Orientado a objetos (C++, Object Pascal, Java (< 8), C# (< 3))
        • Funcional (Haskell, Closure, Clean, Erlang)
        • Lógico (Prolog)
        • Multiparadigma (JavaScript, Java (8+), C# (3+), Ruby, Python, Go) 

        Paradigma funcional de programação
        Baseado no formalismo matemático Cálculo Lambda (Church 1930):

                                                            Programação Imperativa                       Programação Funcional
Como se descreve algo a ser computado                      (*) comandos("como" - imperativa)             expressões  ("o quê" - declarativa)

Funções possuem transparência referencial                   fraco                                        forte
(ausência de efeitos colaterais) 

Objetos imutáveis (*)                                       raro                                         comum


Funções são objetos de primeira ordem                       não                                          sim


Expressividade / código conciso                             baixa                                        alta


Tipagem dinâmica / inferência de tipos                      raro                                         comum
*/
    }
}
