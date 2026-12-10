package revisao.nio.ex08obtendoinformacoesdearquivosediretorios;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {

//        Path base = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex08obtendoinformacoesdearquivosediretorios");
//
//        Path docs = base.resolve("docs");
//        Files.createDirectory(docs);
//
//        Path arquivo = docs.resolve("arquivo.txt");
//        Files.createFile(arquivo);

        Path arquivo = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex08obtendoinformacoesdearquivosediretorios/docs/arquivo.txt");

        System.out.println("Tamanho do arquivo: " + Files.size(arquivo) + "bytes");
        System.out.println("É arquivo?" + Files.isRegularFile(arquivo));
        System.out.println("É diretório?" + Files.isDirectory(arquivo));
        System.out.println("Última modificação: " + Files.getLastModifiedTime(arquivo));
        System.out.println("É oculto? " + Files.isHidden(arquivo));
        System.out.println("Pode ler? " + Files.isReadable(arquivo));
        System.out.println("Pode escrever? " + Files.isWritable(arquivo));
        System.out.println("Pode executar? " + Files.isExecutable(arquivo));


    }
}
