package Semana_1.Aula03_10_12_2026;

public class Estudo_Aula01 {
    public static void main(String[] args) {
        // Aritméticos e resto
        int total = 17;
        int grupos = 5;
        System.out.println("Por grupo: " + (total / grupos)); // 3
        System.out.println("Sobram: " + (total % grupos)); // 2
        System.out.println("É par? " + (total % 2 == 0)); // false
        // Atribuição composta
        int pontos = 0;
        pontos += 10;
        pontos *= 3;
        pontos -= 5;
        System.out.println("Pontos: " + pontos);
        // 25
        // Relacionais e lógicos
        int idade = 20;
        boolean temCarteira = true;
        boolean podeDirigir = idade >= 18 && temCarteira;
        System.out.println("Pode dirigir: " + podeDirigir); // true
        // Precedência e ternário
        System.out.println(2 + 3 * 4); // 14
        System.out.println((2 + 3) * 4); // 20
        String status = idade >= 18 ? "maior" : "menor";
        System.out.println(status); // maior
    }

}
