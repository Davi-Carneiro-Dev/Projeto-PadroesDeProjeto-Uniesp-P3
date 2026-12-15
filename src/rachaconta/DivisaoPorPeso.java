package rachaconta;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class DivisaoPorPeso implements RegraDivisao {
    public String descricao() {
        return "Proporcional aos pesos";
    }

    public List<Long> dividir(long total, List<Participante> pessoas) {
        long soma = pessoas.stream().mapToLong(Participante::peso).sum();
        List<Long> parcelas = new ArrayList<>();
        long[] restos = new long[pessoas.size()];
        long sobra = total;
        for (int i = 0; i < pessoas.size(); i++) {
            long produto = total * pessoas.get(i).peso();
            parcelas.add(produto / soma);
            sobra -= produto / soma;
            restos[i] = produto % soma;
        }

        // Os maiores restos recebem um centavo extra. Empates mantêm a ordem de entrada.
        var ordem = IntStream.range(0, pessoas.size()).boxed()
                .sorted(Comparator.comparingLong((Integer i) -> restos[i]).reversed())
                .toList();
        for (int i = 0; i < sobra; i++) {
            int indice = ordem.get(i);
            parcelas.set(indice, parcelas.get(indice) + 1);
        }
        return List.copyOf(parcelas);
    }
}
