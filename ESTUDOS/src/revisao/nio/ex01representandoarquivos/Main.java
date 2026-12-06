package revisao.nio.ex01representandoarquivos;

import java.io.File;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {

        //na API nio, Path representa o caminho
        //mas para usar esse caminho é necessário
        //um sistema de arquivos FileSystem. Java 7

//        FileSystem fs = FileSystems.getDefault(); //sistema de arquivo
//        Path arquivo1  = fs.getPath("/Users/jadersantos/IdeaProjects/" +
//                "Estudos01/ESTUDOS/src/revisao/nio/ex01representandoarquivos/docs/texto.txt");//caminho

        //forma enxuta Java 11
        Path arquivo1 = Path.of("Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex01representandoarquivos/docs/texto.txt");
        System.out.println("Arquivo 1: " + arquivo1);

        //O Path não faz operações de manipulação de arquivo, só representações.
        Path nomeArquivo = arquivo1.getFileName();
        System.out.println("Nome do arquivo: " + nomeArquivo);
        Path pastaPai = arquivo1.getParent();
        System.out.println("Pasta pai: " + pastaPai);



        //fazendo conversão de nio para io
        File arquivo2 = arquivo1.toFile();

        //convertendo io para nio
        Path arquivo3 = arquivo2.toPath();





    }
}
