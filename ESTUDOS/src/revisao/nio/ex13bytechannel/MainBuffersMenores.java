package revisao.nio.ex13bytechannel;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class MainBuffersMenores {
    public static void main(String[] args) throws IOException {

        Path path = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex13bytechannel/docs/poema.txt");
        ByteBuffer buffer = ByteBuffer.allocate(3);


        //muito cuidado com o tamanho do buffe
        //existem caracteres que tem mais de um byte e podem ficar em buffes separados
        //prejudicando a leitura
        try (ByteChannel channel = Files.newByteChannel(path, StandardOpenOption.READ)) {
            while (channel.read(buffer) > 0) {
                buffer.flip();

                CharBuffer charBuffer = StandardCharsets.UTF_8.decode(buffer);
                System.out.print(charBuffer);

                buffer.clear();
            }
        }
    }
}
