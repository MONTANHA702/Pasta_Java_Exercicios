package revisao.nio.ex14simplificando;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class MainSimplificandoEscrita {
    public static void main(String[] args) throws IOException {

        Path arquivo = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex14simplificando/docs/arquivo.txt");
        Path porLinhas = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex14simplificando/docs/lista.txt");
        Path arrayBytes = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex14simplificando/docs/bytes.txt");

        //para pequenos textos
        Files.writeString(arquivo, "Para escrever pequenos textos");

        //salvando por frases
        var linhas = Arrays.asList("Olha!", "Estamos evoluindo");
        Files.write(porLinhas, linhas);

        //com array de bytes
        byte[] bytes = {79, 108, -61, -95};
        Files.write(arrayBytes, bytes);
    }
}
