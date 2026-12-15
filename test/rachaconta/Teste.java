package rachaconta;

import java.util.ArrayList;
import java.util.List;

public class Teste {
    public static void main(String[] args) {
        var app = new RachaConta();
        var eventos = new ArrayList<Rateio>();
        app.inscrever(eventos::add);
        var grupo = List.of(new Participante("Ana", 1), new Participante("Bia", 1),
                new Participante("Caio", 1));
        var igual = app.calcular("Jantar", 10000, grupo, new DivisaoIgual());
        verificar(igual.parcelas().equals(List.of(3334L, 3333L, 3333L)));
        var dupla = List.of(new Participante("Ana", 1), new Participante("Bia", 2));
        var pesos = app.calcular("Viagem", 10000, dupla, new DivisaoPorPeso());
        verificar(pesos.parcelas().equals(List.of(3333L, 6667L)));
        verificar(eventos.equals(List.of(igual, pesos)));
        try {
            app.calcular("Teste", 0, dupla, new DivisaoIgual());
            throw new AssertionError("Total zero aceito");
        } catch (IllegalArgumentException esperado) {
            verificar(eventos.size() == 2);
        }

        for (var regra : List.of(new DivisaoIgual(), new DivisaoPorPeso())) {
            for (long total = 1; total <= 1000; total++) {
                var valores = regra.dividir(total, dupla);
                verificar(valores.stream().mapToLong(Long::longValue).sum() == total);
            }
        }
        System.out.println("Testes concluídos com sucesso.");
    }

    private static void verificar(boolean valido) {
        if (!valido) throw new AssertionError();
    }
}
