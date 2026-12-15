package rachaconta;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.UUID;

public record ComprovanteArquivo(Path pasta) implements ObservadorRateio {
    public void aoConcluir(Rateio rateio) {
        try {
            Files.createDirectories(pasta);
            Path arquivo = pasta.resolve("rateio-" + UUID.randomUUID() + ".txt");
            Files.writeString(arquivo, rateio.resumo(), StandardOpenOption.CREATE_NEW);
            System.out.println("Comprovante salvo em " + arquivo.toAbsolutePath());
        } catch (IOException erro) {
            System.err.println("Não foi possível salvar o comprovante: " + erro.getMessage());
        }
    }
}
