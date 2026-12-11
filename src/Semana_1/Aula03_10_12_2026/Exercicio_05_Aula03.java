package Semana_1.Aula03_10_12_2026;
import java.util.Scanner;

public class Exercicio_05_Aula03 {
    public static void main(String[] args) {
        var teclado = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = teclado.nextInt();

        System.out.println(idade >= 18);

        System.out.println(idade == 18);

        System.out.println(idade < 18);

        teclado.close();
    }
}
