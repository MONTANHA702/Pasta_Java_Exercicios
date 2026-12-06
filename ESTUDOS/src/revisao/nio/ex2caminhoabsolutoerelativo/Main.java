package revisao.nio.ex2caminhoabsolutoerelativo;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {

        //caminho absoluto: caminho completo desde a raiz
//        Path arquivo = Paths.get("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex2caminhoabsolutoerelativo");

        //caminho relativo
        Path arquivo = Path.of("docs/texto.txt");
        Path arquivoAbsoluto = arquivo.toAbsolutePath();

        System.out.println("Caminho relativo do arquivo: " + arquivo);
        System.out.println("Caminho absoluto do arquivo: " + arquivoAbsoluto);//a raiz é o projeto Estudos01
    }
}
