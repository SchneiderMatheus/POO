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



        Funções são objetos de primeira ordem (ou primeira classe)

        Isso significa que funções podem, por exemplo, serem passadas como parâmetros de
        métodos, bem como retornadas como resultado de métodos

        public class Program {
            public static int compareProducts(Product p1, Product p2) {
                return p1.getPrice().compareTo(p2.getPrice());
            }
            public static void main(String[] args) {
                List<Product> list = new ArrayList<>();
                list.add(new Product("TV", 900.00));
                list.add(new Product("Notebook", 1200.00));
                list.add(new Product("Tablet", 450.00));
                list.sort(Program::compareProducts);
                list.forEach(System.out::println);
            }
        }

                    Utilizamos aqui
                    "method references"
                    Operador ::
                    Sintaxe:
                    Classe::método





                    Expressividade / código conciso
                Integer sum = 0;
                for (Integer x : list) {
                sum += x;
                }

                vs.

                Integer sum = list.stream().reduce(0, Integer::sum);




                Tipagem dinâmica / inferência de tipos
    public static void main(String[] args) {
        List<Product> list = new ArrayList<>();
        list.add(new Product("TV", 900.00));
        list.add(new Product("Notebook", 1200.00));
        list.add(new Product("Tablet", 450.00));

        list.sort((p1, p2) -> p1.getPrice().compareTo(p2.getPrice()));

        list.forEach(System.out::println);
    }


        O que são "expressões lambda"?
Em programação funcional, expressão lambda corresponde a uma
função anônima de primeira classe.
    public class Program {
        public static int compareProducts(Product p1, Product p2) {
        return p1.getPrice().compareTo(p2.getPrice());
        }
        public static void main(String[] args) {
        (...)
        list.sort(Program::compareProducts);
        list.sort((p1, p2) -> p1.getPrice().compareTo(p2.getPrice()));
        (...)



        Interface Funcional:

        É uma interface que possui um único método abstrato. Suas implementações serão tratadas como expressões lambda.

        public class MyComparator implements Comparator<Product> {
        @Override
        public int compare(Product p1, Product p2) {
        return p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase());
        }
    }
        public static void main(String[] args) {
        (...)
        list.sort(new MyComparator());


        Algumas outras interfaces funcionais comuns
        • Predicate
        • https://docs.oracle.com/javase/8/docs/api/java/util/function/Predicate.html
        • Function
        • https://docs.oracle.com/javase/8/docs/api/java/util/function/Function.html
        • Consumer
        • https://docs.oracle.com/javase/8/docs/api/java/util/function/Consumer.html
        • Nota: ao contrário das outras interfaces funcionais, no caso do Consumer, é
        esperado ele possa gerar efeitos colaterais


        Versões:
        • Implementação da interface
        • Reference method com método estático
        • Reference method com método não estático
        • Expressão lambda declarada
        • Expressão lambda inline


        Consumer
https://docs.oracle.com/javase/10/docs/api/java/util/function/Consumer.html

        public interface Consumer<T> {
            void accept(T t);
        }

        Function
https://docs.oracle.com/javase/10/docs/api/java/util/function/Function.html

    public interface Function<T, R> {
       R apply(T t);
    }

    Problema exemplo
Fazer um programa que, a partir de uma lista de produtos, gere uma
nova lista contendo os nomes dos produtos em caixa alta.
List<Product> list = new ArrayList<>();
list.add(new Product("Tv", 900.00));
list.add(new Product("Mouse", 50.00));
list.add(new Product("Tablet", 350.50));
list.add(new Product("HD Case", 80.90));

Nota sobre a função map
• A função "map" (não confunda com a estrutura de dados Map) é uma
função que aplica uma função a todos elementos de uma stream.
• Conversões:
• List para stream: .stream()
• Stream para List: .collect(Collectors.toList())

Criando funções que recebem funções como argumento

Recordando
• removeIf(Predicate)
• foreach(Consumer)
• map(Function)


Stream
• É uma sequencia de elementos advinda de uma fonte de dados que
oferece suporte a "operações agregadas".
• Fonte de dados: coleção, array, função de iteração, recurso de E/S
• Sugestão de leitura:
http://www.oracle.com/technetwork/pt/articles/java/streams-api-java-8-3410098-ptb.html

Características
• Stream é uma solução para processar sequências de dados de forma: • Declarativa (iteração interna: escondida do programador)
• Parallel-friendly (imutável -> thread safe)
• Sem efeitos colaterais
• Sob demanda (lazy evaluation)
• Acesso sequencial (não há índices)
• Single-use: só pode ser "usada" uma vez
• Pipeline: operações em streams retornam novas streams. Então é possível criar uma cadeia de operações (fluxo de processamento).

Operações intermediárias e terminais
• O pipeline é composto por zero ou mais operações intermediárias e
uma terminal.
• Operação intermediária:
• Produz uma nova streams (encadeamento)
• Só executa quando uma operação terminal é invocada (lazy evaluation)
• Operação terminal:
• Produz um objeto não-stream (coleção ou outro)
• Determina o fim do processamento da stream

Operações intermediárias
• filter
• map
• flatmap
• peek
• distinct
• sorted
• skip
• limit (*)
* short-circuit

Operações terminais
• forEach
• forEachOrdered
• toArray
• reduce
• collect
• min
• max
• count
• anyMatch (*)
• allMatch (*)
• noneMatch (*)
• findFirst (*)
• findAny (*
*/
    }
}
