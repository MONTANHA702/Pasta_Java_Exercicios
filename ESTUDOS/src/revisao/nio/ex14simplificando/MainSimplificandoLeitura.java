package revisao.nio.ex14simplificando;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class MainSimplificandoLeitura {
    public static void main(String[] args) throws IOException {
//
//        Path base = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex14simplifiicandoleituracomfiles");
//        Path docs = base.resolve("docs");
//        Path poema = docs.resolve("poema.txt");
//        Files.createDirectory(docs);
//        Files.createFile(poema);


        Path poema = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex14simplifiicandoleituracomfiles/docs/poema.txt");

        try (var stream = Files.lines(poema, StandardCharsets.UTF_8)){
            stream.forEach(System.out::println);
        }

        //outra forma
        //o .readAllLines já abre e fecha
        //não usar para arquivos muito grandes senão estoura a memória
        System.out.println("--------");
        Files.readAllLines(poema).forEach(System.out::println);

        //para arquivos pequenos
        System.out.println("--------");
        String conteudo = Files.readString(poema, StandardCharsets.UTF_8);
        System.out.println(conteudo);

        //para ver os bytes
        System.out.println("---------");
        byte[] conteudoBytes = Files.readAllBytes(poema);
        System.out.println(Arrays.toString(conteudoBytes));
    }
}
