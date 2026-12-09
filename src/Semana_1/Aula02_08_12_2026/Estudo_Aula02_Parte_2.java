package Semana_1.Aula02_08_12_2026;
import java.util.Scanner;

public class Estudo_Aula02_Parte_2 {
    public static void main(String[] args) {
      Scanner teclado = new Scanner((System.in));

      System.out.print(("Digite seu nome: "));
      String nome = teclado.nextLine();

      System.out.print(("Digite sua idade: "));
      int idade = teclado.nextInt();

      System.out.print(("Digite sua altura: "));
      double altura = teclado.nextDouble();

      System.out.print("Olá, " + nome + "! Você tem " + idade
      + " anos e " + altura + "m de altura.");

      teclado.close();
    }
}
