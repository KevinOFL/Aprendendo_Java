package Semana_1.Data_01_07_12_2026;

public class ExerciciosDia01 {
    public static void main(String[] args) {
        // Exercicio 1 - Perfil
        String nome = "Kevin";
        int idade = 23;
        double altura = 1.78;
        double peso = 78;
        boolean ativo = true;
        char inicial = 'K';

        IO.println("Nome: " + nome);
        IO.println("Idade: " + idade);
        IO.println("Altura: " + altura);
        IO.println("Peso: " + peso);
        IO.println("Ativo: " + ativo);
        IO.println("Inicial: " + inicial);

        // Exercicio 2 - Cálculo de IMC
        double imc =  peso / (altura * altura);
        System.out.printf("IMC: %.2f%n", imc);

        // Exercicio 3 - Divisão inteira
        int x = 7;
        int y = 2;
        double xd = 7;
        double yd = 2;

        IO.println(x / y);
        IO.println(x % y);
        IO.println(xd / yd);
        // Anotação: o primeiro veio em valor 3 por conta de ser uma variavel do tipo inteiro e não tem ponto decimal
        // O segundo resultado e uma divisão com resto de divisão, que é 1
        // E o terceiro como as variaveis são do tipo double, veio um valor com ponto decimal e exato

        // Exercicio 4 - Temperatura
        double celsius = 25.0;
        final double FATOR = 9.0 / 5.0;
        double fahrenheit = (celsius * FATOR + 32);
        IO.println("Fahrenheit: " + fahrenheit);

        // Exercicio 5 - Erro de próposito
        //int numero = 3.5;
        //IO.println("Numero: " + numero);

        // O erro dis que não é possivel converter um valor do tipo double para o tipo int (inteiro).

        // Exercicio 6 - Limites
        IO.println(Byte.MAX_VALUE);
        IO.println(Short.MAX_VALUE);
        IO.println(Integer.MAX_VALUE);
        IO.println(Long.MAX_VALUE);

        //byte num = 200;
        //IO.println(num);

        // O erro que aparece fala que não é possivel converter um valor int para byte.

    }
}
