public class Aula17 {
    public static void main(String[] args) {
        /*
        Generics
        • Generics permitem que classes, interfaces e métodos possam ser
        parametrizados por tipo. Seus benefícios são:
        • Reuso
        • Type safety
        • Performance
        • Uso comum: coleções
        List<String> list = new ArrayList<>();
        list.add("Maria");
        String name = list.get(0)

        Problema motivador 1 (reuso)

        Deseja-se fazer um programa que leia uma quantidade N, e depois N números
        inteiros. Ao final, imprima esses números de forma organizada conforme
        exemplo. Em seguida, informar qual foi o primeiro valor informado.

        How many values? 3 Criar um serviço de impressão:
        10
        8
        23
        [10, 8, 23]
        First: 10

        Problema motivador 2 (type safety & performance)
        Deseja-se fazer um programa que leia uma quantidade N, e depois N nomes de
        pessoas. Ao final, imprima esses números de forma organizada conforme
        exemplo. Em seguida, informar qual foi o primeiro valor informado.

        How many values? 3 Criar um serviço de impressão:
        10
        8
        23
        [10, 8, 23]
        First: 10

        Solução com generics
        Deseja-se fazer um programa que leia uma quantidade N, e depois N números
        inteiros. Ao final, imprima esses números de forma organizada conforme
        exemplo. Em seguida, informar qual foi o primeiro valor informado.

        Usando Generics


        Genéricos delimitados
        Problema

        Uma empresa de consultoria deseja avaliar a performance de produtos,
        funcionários, dentre outras coisas. Um dos cálculos que ela precisa é encontrar
        o maior dentre um conjunto de elementos. Fazer um programa que leia um
        conjunto de produtos a partir de um arquivo, conforme exemplo, e depois
        mostre o mais caro deles.

        Criar um serviço de cálculo:

        Computer,890.50
        IPhone X,910.00
        Tablet,550.00
        Most expensive:
        IPhone, 910.00

            package services;
        import java.util.List;
        public class CalculationService {
            public static <T extends Comparable<T>> T max(List<T> list) {
            if (list.isEmpty()) {
            throw new IllegalStateException("List can't be empty");
            }
            T max = list.get(0);
            for (T item : list) {
            if (item.compareTo(max) > 0) {
            max = item;
            }
            }
            return max;
            }
        }


        Versão alternativa (completa)
        public static <T extends Comparable<? super T>> T max(List<T> list) {
        if (list.isEmpty()) {
        throw new IllegalStateException("List can't be empty");
        }
        T max = list.get(0);
        for (T item : list) {
        if (item.compareTo(max) > 0) {
        max = item;
        }
        }
        return max;
        }

        Tipos curinga (wildcard types)

        Generics são invariantes
        List<Object> não é o supertipo de qualquer tipo de lista:

        List<Object> myObjs = new ArrayList<Object>();
        List<Integer> myNumbers = new ArrayList<Integer>();
        myObjs = myNumbers; // erro de compilação

        O supertipo de qualquer tipo de lista é List<?>. Este é um tipo curinga:

        List<?> myObjs = new ArrayList<Object>();
        List<Integer> myNumbers = new ArrayList<Integer>();
        myObjs = myNumbers;

        Com tipos curinga podemos fazer métodos
        que recebem um genérico de "qualquer tipo":
        
        package application;
        import java.util.Arrays;
        import java.util.List;
        public class Program {
        public static void main(String[] args) {
        List<Integer> myInts = Arrays.asList(5, 2, 10);
        printList(myInts);
        }
        public static void printList(List<?> list) {
        for (Object obj : list) {
        System.out.println(obj);
        }
        }
        }


        Princípio get/put - covariância
        List<Integer> intList = new ArrayList<Integer>();
        intList.add(10);
        intList.add(5);

        List<? extends Number> list = intList;

        Number x = list.get(0);

        list.add(20); // erro de compilacao


        get - OK
        put - ERROR

        Princípio get/put - contravariância
        List<Object> myObjs = new ArrayList<Object>();
        myObjs.add("Maria");
        myObjs.add("Alex");
        List<? super Number> myNums = myObjs;
        myNums.add(10);
        myNums.add(3.14);
        Number x = myNums.get(0); // erro de compilacao

        get - ERROR
        put - OK

        hashCode e equals
        • São operações da classe Object utilizadas para comparar se um objeto
        é igual a outro
        • equals: lento, resposta 100%
        • hashCode: rápido, porém resposta positiva não é 100%
        • Tipos comuns (String, Date, Integer, Double, etc.) já possuem
        implementação para essas operações. Classes personalizadas
        precisam sobrepô-las.

        Equals
        Método que compara se o objeto é igual a outro, retornando
        true ou false.
        String a = "Maria";
        String b = "Alex";
        System.out.println(a.equals(b));

        HashCode
        Método que retorna um número inteiro representando um código gerado
        a partir das informações do objeto
        String a = "Maria";
        String b = "Alex";
        System.out.println(a.hashCode());
        System.out.println(b.hashCode());

        Regra de ouro do HashCode
        • Se o hashCode de dois objetos for diferente, então os dois objetos são
        diferentes
        • Se o código de dois objetos for igual, muito provavelmente os objetos
        são iguais (pode haver colisão)

        Set<T>
        • Representa um conjunto de elementos (similar ao da Álgebra)
        • Não admite repetições
        • Elementos não possuem posição
        • Acesso, inserção e remoção de elementos são rápidos
        • Oferece operações eficientes de conjunto: interseção, união, diferença.
        • Principais implementações:
        • HashSet - mais rápido (operações O(1) em tabela hash) e não ordenado
        • TreeSet - mais lento (operações O(log(n)) em árvore rubro-negra) e ordenado pelo
        compareTo do objeto (ou Comparator)
        • LinkedHashSet - velocidade intermediária e elementos na ordem em que são adicionados


        Alguns métodos importantes
        • add(obj), remove(obj), contains(obj) • Baseado em equals e hashCode
        • Se equals e hashCode não existir, é usada comparação de ponteiros
        • clear()
        • size()
        • removeIf(predicate)
        • addAll(other) - união: adiciona no conjunto os elementos do outro conjunto, sem repetição
        • retainAll(other) - interseção: remove do conjunto os elementos não contitos em other
        • removeAll(other) - diferença: remove do conjunto os elementos contidos em other

        Como as coleções Hash testam igualdade?
        • Se hashCode e equals estiverem implementados:
        • Primeiro hashCode. Se der igual, usa equals para confirmar.
        • Lembre-se: String, Integer, Double, etc. já possuem equals e hashCode
        • Se hashCode e equals NÃO estiverem implementados:
        • Compara as referências (ponteiros) dos objetos.

        Recordando as implementações
        • Principais implementações:
        • HashSet - mais rápido (operações O(1) em tabela hash) e não ordenado
        • TreeSet - mais lento (operações O(log(n)) em árvore rubro-negra) e ordenado
        pelo compareTo do objeto (ou Comparator)
        • LinkedHashSet - velocidade intermediária e elementos na ordem em que são
        adicionados


        Map<K,V>
        • https://docs.oracle.com/javase/10/docs/api/java/util/Map.html
        • É uma coleção de pares chave / valor
        • Não admite repetições do objeto chave
        • Os elementos são indexados pelo objeto chave (não possuem posição)
        • Acesso, inserção e remoção de elementos são rápidos
        • Uso comum: cookies, local storage, qualquer modelo chave-valor
        • Principais implementações:
        • HashMap - mais rápido (operações O(1) em tabela hash) e não ordenado
        • TreeMap - mais lento (operações O(log(n)) em árvore rubro-negra) e ordenado pelo
        compareTo do objeto (ou Comparator)
        • LinkedHashMap - velocidade intermediária e elementos na ordem em que são adicionados

        Alguns métodos importantes
        • put(key, value), remove(key), containsKey(key), get(key)
        • Baseado em equals e hashCode
        • Se equals e hashCode não existir, é usada comparação de ponteiros
        • clear()
        • size()
        • keySet() - retorna um Set<K>
        • values() - retornaa um Collection<V>
         */
    }
}
