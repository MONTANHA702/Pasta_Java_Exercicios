package revisao.nio.ex13bytechannel;


//Para resolver o problema da quebra dos bytes
//usamos BufferedReader da IO, porém tem a implementacão NIO

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;

public class MainBufferMenoresResolvido {
    public static void main(String[] args) throws IOException {


        Path path = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex13bytechannel/docs/poema.txt");
        ByteBuffer buffer = ByteBuffer.allocate(40);

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            //lendo linha a linha
            reader.lines().forEach(System.out::println);
        }
    }
}
