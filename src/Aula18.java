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


        Transparência referencial: 
        Uma função possui transparência referencial se seu resultado for sempre o mesmo
        para os mesmos dados de entrada. Benefícios: simplicidade e previsibilidade

        package application;
        import java.util.Arrays;
        public class Program {
            public static int globalValue = 3;
            public static void main(String[] args) {
                int[] vect = new int[] {3, 4, 5};
                changeOddValues(vect); 
                System.out.println(Arrays.toString(vect));
            }

            public static void changeOddValues(int[] numbers) { // o valor dessa função dependo de um valor fora (que no caso e o globalvalue), por isso ela não tem transparencia referencial
                for (int i=0; i<numbers.length; i++) {
                    if (numbers[i] % 2 != 0) {
                        numbers[i] += globalValue;
                        }
                    }
            }
        }
*/
    }
}
