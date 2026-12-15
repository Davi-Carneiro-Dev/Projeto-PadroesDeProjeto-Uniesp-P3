package rachaconta;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public record Rateio(String despesa, String regra, long total, List<Participante> pessoas,
                     List<Long> parcelas) {
    public String resumo() {
        var moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
        var texto = new StringBuilder("RachaConta | ").append(despesa)
                .append("\nDivisão: ").append(regra).append("\n");
        for (int i = 0; i < pessoas.size(); i++) {
            Participante pessoa = pessoas.get(i);
            texto.append(pessoa.nome()).append(" (peso ").append(pessoa.peso()).append(") — ")
                    .append(moeda.format(BigDecimal.valueOf(parcelas.get(i), 2))).append("\n");
        }
        return texto.append("Total: ").append(moeda.format(BigDecimal.valueOf(total, 2)))
                .append("\n").toString();
    }
}
