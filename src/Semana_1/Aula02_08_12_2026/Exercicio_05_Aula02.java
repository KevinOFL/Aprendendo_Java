package Semana_1.Aula02_08_12_2026;

public class Exercicio_05_Aula02 {
    public static void main(String[] args) {
        System.out.println("(int) 7.9 = " + (int) 7.9
                + " — truncou: descartou a parte decimal, sem arredondar.");
        System.out.println("(double) 7 / 2 = " + (double) 7 / 2
                + " — resultado decimal: 7 foi convertido para double antes da divisão.");
        System.out.println("(char) 65 = " + (char) 65
                + " — virou a letra correspondente ao código 65 (A).");
        System.out.println("(byte) 130 = " + (byte) 130
                + " — deu a volta: 130 não cabe em byte e resulta em -126.");
        System.out.println("(int) 3000000000L = " + (int) 3000000000L
                + " — deu a volta: o valor excede o limite de int.");

        System.out.println("7 / 2 = " + (7 / 2)
                + " — divisão inteira: descartou o resto e resultou em 3.");
    }
}
