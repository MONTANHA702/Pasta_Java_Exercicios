package revisao.nio.ex11charbuffer;

import java.nio.CharBuffer;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        CharBuffer charBuffer = CharBuffer.allocate(1000);//1000 caracteres
        charBuffer.put('O');
        charBuffer.put('l');
        charBuffer.put('a');

        System.out.println(Arrays.toString(charBuffer.array()));

        //para ler o conteúdo dentro do buffer
        //faz um flip para voltar ao início
        charBuffer.flip();
//        charBuffer.chars().forEach(c -> System.out.print((char) c));
        System.out.println(charBuffer);
    }
}
