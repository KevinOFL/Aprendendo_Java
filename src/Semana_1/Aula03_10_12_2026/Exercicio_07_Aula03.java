package Semana_1.Aula03_10_12_2026;
import java.util.Scanner;

public class Exercicio_07_Aula03 {
    public static void main(String[] args) {
        var teclado = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = teclado.nextInt();

        System.out.println(numero % 2 == 0 ? "Par : " + numero % 2 : "Impar : " + numero % 2);

        teclado.close();
    }
}
