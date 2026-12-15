package rachaconta;

import java.util.List;
import java.util.stream.IntStream;

public class DivisaoIgual implements RegraDivisao {
    public String descricao() {
        return "Igual";
    }

    public List<Long> dividir(long total, List<Participante> pessoas) {
        int quantidade = pessoas.size();
        long base = total / quantidade;
        long sobra = total % quantidade;
        return IntStream.range(0, quantidade)
                .mapToObj(i -> base + (i < sobra ? 1 : 0))
                .toList();
    }
}
