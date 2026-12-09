package Semana_1.Aula02_08_12_2026;

public class Estudo_Aula02_Parte_1 {
    static void main() {
        int idade; // Declaração sem valor.
        idade = 25; // Inicializa depois a variavel com a adição do valor.

        double altura = 1.78; // Declara e inicializa a variavel com o valor.

        int x = 5, y = 6, z = 7; // Declara e inicializa multiplas variaveis do mesmo tipo na mesma linha.

        // Anotação 1: Variaveis contantes com mais de uma palavra se adiciona por convenção
        // o "_" entre as palavras e se escreve todas as letras em maiusculo.
        final int VALOR_CONSTANTE = 100;

        // Conversão automática - Widening
        int numero = 100;
        double decimal = numero;        // funciona: int cabe em double
        long grande = 100;              // funciona: o literal 100 é int, cabe em long
        char letra = 'A';
        int codigo = letra;             // funciona: char vira o código 65

        // Conversão explicita - Casting - Com possível perda, você pede com (tipo)
        double preco = 9.99;
        int inteiro = (int) preco;      // 9 — a parte decimal é descartada, não arredondada
        // O corte de valor foi por truncamento, ou seja, o valor decimal foi cortado e não arredondado.

        double valor = 3.99;
        int cortado = (int) valor;      // 3

        long populacao = 3000000000L;
        int pequeno = (int) populacao;  // -1294967296 — estourou o limite do int e "deu a volta"

        byte b = (byte) 200;            // -56 — 200 não cabe em byte, o valor "dá a volta"

        int codigo2 = 66;
        char letra2 = (char) codigo;     // 'B' — o número vira o caractere correspondente
    }

}
