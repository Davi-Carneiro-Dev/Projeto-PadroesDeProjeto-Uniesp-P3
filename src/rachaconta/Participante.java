package rachaconta;

public record Participante(String nome, int peso) {
    public Participante {
        nome = nome.strip();
        if (nome.isBlank() || peso < 1 || peso > 1000) {
            throw new IllegalArgumentException("Informe um nome e um peso de 1 a 1000.");
        }
    }
}
