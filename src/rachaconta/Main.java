package rachaconta;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        var app = new RachaConta();
        app.inscrever(rateio -> System.out.print("\n" + rateio.resumo()));
        app.inscrever(new ComprovanteArquivo(Path.of("comprovantes")));

        System.out.println("RachaConta | Divisão de despesas");
        String despesa = ler("Descrição da despesa: ", ".+");
        long total;
        do {
            String valor = ler("Total em reais (ex. 75,90): ", "[0-9]{1,9}([.,][0-9]{1,2})?");
            total = new BigDecimal(valor.replace(',', '.')).movePointRight(2).longValueExact();
            if (total == 0) System.out.println("O total deve ser positivo.");
        } while (total == 0);

        int quantidade = inteiro("Quantidade de pessoas", 2, 100);
        boolean porPeso = inteiro("Divisão [1] igual ou [2] por peso", 1, 2) == 2;
        RegraDivisao regra = porPeso ? new DivisaoPorPeso() : new DivisaoIgual();
        var pessoas = new ArrayList<Participante>();
        for (int i = 1; i <= quantidade; i++) {
            String nome = ler("Nome da pessoa " + i + ": ", ".+");
            int peso = porPeso ? inteiro("Peso de " + nome, 1, 1000) : 1;
            pessoas.add(new Participante(nome, peso));
        }
        app.calcular(despesa, total, pessoas, regra);
    }

    private static int inteiro(String mensagem, int min, int max) {
        while (true) {
            int numero = Integer.parseInt(ler(mensagem + " (" + min + " a " + max + "): ", "[0-9]{1,4}"));
            if (numero >= min && numero <= max) return numero;
            System.out.println("Número fora do intervalo.");
        }
    }

    private static String ler(String mensagem, String formato) {
        while (true) {
            System.out.print(mensagem);
            String valor = entrada.nextLine().strip();
            if (valor.matches(formato)) return valor;
            System.out.println("Entrada inválida. Tente novamente.");
        }
    }
}
