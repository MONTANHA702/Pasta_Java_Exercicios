package revisao.nio.ex13bytechannel;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Main {
    public static void main(String[] args) throws IOException {

//        Path base = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex13bytechannel");
//        Path docs = base.resolve("docs");
//        Files.createDirectory(docs);
//        Path poema = docs.resolve("poema.txt");
//        Files.createFile(poema);

        Path path = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex13bytechannel/docs/poema.txt");
        ByteBuffer buffer = ByteBuffer.allocate(1024);

        try (ByteChannel channel = Files.newByteChannel(path, StandardOpenOption.READ)) {
            channel.read(buffer);

            buffer.flip();
//            System.out.println(buffer.position());
//            System.out.println(buffer.limit());

            CharBuffer charBuffer = StandardCharsets.UTF_8.decode(buffer);
            System.out.print(charBuffer);
        }

    }
}
