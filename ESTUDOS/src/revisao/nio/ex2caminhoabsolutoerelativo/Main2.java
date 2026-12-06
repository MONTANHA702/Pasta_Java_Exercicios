package revisao.nio.ex2caminhoabsolutoerelativo;

import java.nio.file.Path;

public class Main2 {
    public static void main(String[] args) {

        Path pasta = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex2caminhoabsolutoerelativo");
        Path arquivo1 = Path.of("docs/texto.txt");
        Path arquivoResolvido = pasta.resolve(arquivo1);
        System.out.println("Arquivo resolvido: " + arquivoResolvido);
    }
}
