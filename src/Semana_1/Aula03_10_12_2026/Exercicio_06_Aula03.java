package Semana_1.Aula03_10_12_2026;
import java.util.Scanner;

public class Exercicio_06_Aula03 {
    public static void main(String[] args) {
        var teclado = new Scanner(System.in);
        System.out.print("Digite sua nota: ");
        double nota = teclado.nextDouble();

        System.out.println(nota >= 6.0 ? "Aprovado" : "Reprovado");

        teclado.close();
    }
}
