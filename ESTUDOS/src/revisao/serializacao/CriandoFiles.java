package revisao.serializacao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class CriandoFiles {
    public static void main(String[] args) throws IOException {

        Path serializaveis = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/serializacao/serializaveis.txt");

        var textos = Arrays.asList("Serializar é deixar uma classe pronta para ser transferida, transformando-a em bits",
        "Para uma classe ser serializável ela deve implementar a interface Serializable",
        "Todas as variáveis dessa classe também devem ser serializavéis.");

        Files.write(serializaveis, textos);
    }
}
