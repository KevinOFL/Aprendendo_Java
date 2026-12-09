package Semana_1.Aula02_08_12_2026;
import java.util.Scanner;

public class Exercicio_06_Aula02 {
    public static void main(String[] args) {
        var teclado = new Scanner(System.in);

        IO.println("Digite seu nome: ");
        String nome = teclado.nextLine();

        IO.println("Digite sua idade: ");
        int idade = teclado.nextInt();
        teclado.nextLine(); // Limpar o buffer do teclado
        IO.println("Digite sua altura: ");
        double altura = teclado.nextDouble();

        IO.println(("Seu nome é: " + nome + "\nSua idade é: " + idade + "\nSua altura é: " + altura + "m"));

        // Segundo programa

        double celsius;
        final double FATOR = 9.0 / 5.0;
        final int AJUSTE = 32;

        IO.println("Digite a temperatura em Celsius: ");
        celsius = teclado.nextDouble();

        double fahrenheit = celsius * FATOR + AJUSTE;
        IO.println("A temperatura em Fahrenheit é: " + fahrenheit + "°F");









    }
}
