package Semana_1.Aula02_08_12_2026;

public class Exercicio_03_Aula02 {
    public static void main(String[] args) {
        final double REAJUSTE = 1.08;
        double salarioAtual = 2700;

        IO.println("Salario atual: " + salarioAtual + "\nRecebeu um reajuste de 8%."
        + "\nNovo salário com o reajuste: " + (salarioAtual  * REAJUSTE));
        // REAJUSTE = 1.10;

        // O erro que gera e que não é possivel alterar o valor de uma variavel CONSTANTE.
    }
}
