package revisao.nio.ex12convertendobytebufferemcharbuffer;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        //System.out.println(Arrays.toString("Olá".getBytes(StandardCharsets.UTF_8)));
        //[79, 108, -61, -95]

        ByteBuffer buffer = ByteBuffer.allocate(1024);
        buffer.put((byte) 79);
        buffer.put((byte) 108);
        buffer.put((byte) -61);
        buffer.put((byte) -95);

        //System.out.println(Arrays.toString(buffer.array()));

        //fazendo a conversão para char
        buffer.flip();
        Charset charset = StandardCharsets.UTF_8;//padrão de conversão UTF-8
        CharBuffer charBuffer = charset.decode(buffer);
        System.out.println(charBuffer);





    }
}
