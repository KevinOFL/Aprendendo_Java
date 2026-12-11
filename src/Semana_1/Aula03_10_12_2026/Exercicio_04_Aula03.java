package Semana_1.Aula03_10_12_2026;

public class Exercicio_04_Aula03 {
    public static void main(String[] args) {
        int n = 5;

        System.out.println(++n);
        // ++n incrementa o valor de n antes de imprimir, então o valor impresso será 6.
        System.out.println(n++);
        // n++ incrementa o valor de n depois de imprimir, então o valor impresso será 6, mas o valor de n será 7 após essa linha.
        System.out.println(n);
        // O valor de n agora é 7, pois foi incrementado na linha anterior.
    }
}
