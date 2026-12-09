package Semana_1.Aula02_08_12_2026;

public class VariaveisProfundidade {
    public static void main(String[] args) {
        // 1. Declaração e inicialização, de três jeitos
        int idade;                  // declarada
        idade = 25;                 // inicializada depois
        double altura = 1.78;       // declarada e inicializada
        int x = 5, y = 10;          // duas do mesmo tipo na mesma linha
        System.out.println("Idade: " + idade + " | Altura: " + altura
                + " | Soma: " + (x + y));

        // 2. Escopo: a variável do bloco morre no fim do bloco
        if (idade >= 18) {
            String status = "maior de idade";
            System.out.println("Status: " + status);
        }
        // System.out.println(status); // descomente para ver o erro de escopo

        // 3. Constante: o valor é dado uma vez e não muda
        final double FATOR = 9.0 / 5.0;
        double celsius = 25.0;
        double fahrenheit = celsius * FATOR + 32;
        System.out.println("25°C = " + fahrenheit + "°F");
        // FATOR = 2.0; // descomente para ver o erro de final

        // 4. var: o compilador descobre o tipo
        var cidade = "São Paulo";   // String
        var ano = 2026;             // int
        var preco = 19.90;          // double
        System.out.println(cidade + " - " + ano + " - R$ " + preco);
        // ano = "2027"; // descomente para ver o erro: var não muda de tipo

        // 5. Casting: automático e explícito
        int numero = 100;
        double decimal = numero;          // automático: 100.0
        double valor = 9.99;
        int cortado = (int) valor;        // explícito: 9 (trunca, não arredonda)
        int codigo = 66;
        char letra = (char) codigo;       // explícito: 'B'
        byte b = (byte) 200;              // explícito: -56 (deu a volta)
        System.out.println("decimal: " + decimal + " | cortado: " + cortado
                + " | letra: " + letra + " | byte 200: " + b);
    }
}
