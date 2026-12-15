package rachaconta;

import java.util.ArrayList;
import java.util.List;

public class RachaConta {
    private final List<ObservadorRateio> observadores = new ArrayList<>();

    public void inscrever(ObservadorRateio observador) {
        observadores.add(observador);
    }

    public Rateio calcular(String despesa, long total, List<Participante> pessoas, RegraDivisao regra) {
        if (despesa.isBlank() || total < 1 || total > 99_999_999_999L || pessoas.size() < 2) {
            throw new IllegalArgumentException("Verifique a despesa, o valor e a quantidade de pessoas.");
        }
        var grupo = List.copyOf(pessoas);
        var parcelas = regra.dividir(total, grupo);
        var resultado = new Rateio(despesa, regra.descricao(), total, grupo, parcelas);
        for (var observador : observadores) {
            observador.aoConcluir(resultado);
        }
        return resultado;
    }
}
