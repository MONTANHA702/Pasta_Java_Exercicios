package revisao.nio.ex09listandoconteudodediretorios;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {

//        Path base = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex09listandoconteudodediretorios");
//        Path projeto = base.resolve("docs/projeto");
//        Files.createDirectories(projeto);
//
//        Path anotacoes = projeto.resolve("anotacoes.txt");
//        Path estudos = projeto.resolve("estudos.txt");
//        Path instrucoes = projeto.resolve("instrucoes.md");
//        Path leia = projeto.resolve("leia-me.txt");
//        Path reuniao = projeto.resolve("reuniao-projeto.txt");
//
//        Files.createFile(anotacoes);
//        Files.createFile(estudos);
//        Files.createFile(instrucoes);
//        Files.createFile(leia);
//        Files.createFile(reuniao);

        Path docs = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex09listandoconteudodediretorios/docs/projeto");

        try (var stream = Files.list(docs)) {
            stream.map(Path::getFileName)
                    .forEach(System.out::println);

        }

    }
}
