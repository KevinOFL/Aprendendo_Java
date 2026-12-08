//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Também e possivel escrever esse código assim: System.out.println("Olá, Java!");
    IO.println("Olá, Java!");
    // Aqui acima usamos a classe IO que é uma classe de apoio para facilitar a escrita de código em Java.

    // 1. Um dado para cada tipo:
    int idade = 25;
    double altura = 1.78;
    float preco = 109.99f;
    long populacao = 12000000L;
    char inicial = 'K';
    boolean ativo = true;
    String sobrenome = "da Silva";

    IO.println("Nome: Kevin " + sobrenome);
    IO.println("Idade: " + idade + " anos");
    IO.println("Altura : " + altura + " m");
    IO.println("Preço: R$" + preco);
    IO.println("Inicial: " + inicial + " | Ativo: " + ativo);

    // 2. Limite dos tipos inteiros:
    IO.println("\nMaior byte: " + Byte.MAX_VALUE);
    IO.println("Maior int: " + Integer.MAX_VALUE);
    IO.println("Maior long: " + Long.MAX_VALUE);

    // 3. A divisão inteira
    int a = 5;
    int b = 2;
    System.out.println("5 / 2 (int): " + (a / b));             // 2
    System.out.println("5 / 2 (double): " + ((double) a / b)); // 2.5

    // 4. var: o compilador descobre o tipo (só para variáveis locais)
    var cidade = "São Paulo";   // String
    var ano = 2026;             // int
    System.out.println(cidade + " - " + ano);

    // 5. final: constante, o valor não muda depois
    final double PI = 3.14159;
    double raio = 5.0;
    System.out.println("Área do círculo: " + (PI * raio * raio));


}


// Anotação 1: Primeiramente você escreve o código em um .java,
// logo após executar pela primeira vez seu código  compilado pelo "javac"
// que gera um bytecode, que é lido pela "JVM (Java Virtual MAchine)" e o executa.

// Anotação 2: Tipo String não é um "Tipo" mas sim uma "Classe".

// Anotação 3: O tipo "var" identifica automaticamente o tipo de um dado (mas só pra variaveis locais) quando o valor do dado e entregue a variavel.
// E o tipo "constante" e um valor inauteravel dentro do programa e por conveção se declara a varaivel em letra maiuscula.
