package rachaconta;

import java.util.List;

// Strategy: cada regra define como calcular as parcelas em centavos.
public interface RegraDivisao {
    String descricao();
    List<Long> dividir(long total, List<Participante> pessoas);
}
