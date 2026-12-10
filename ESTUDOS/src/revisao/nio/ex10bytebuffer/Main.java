package revisao.nio.ex10bytebuffer;

import java.nio.ByteBuffer;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        ByteBuffer buffer = ByteBuffer.allocate(1024);//1kb

        System.out.println(buffer.limit());
        System.out.println(buffer.position());
        buffer.put((byte) 1);
        System.out.println(buffer.position());
        buffer.put((byte) 2);
        System.out.println(buffer.position());
        buffer.put((byte) 3);
        System.out.println(buffer.position());

        //para voltar para a posição 0
        buffer.flip();
        buffer.put((byte) 40);
        //depois de um flip, o buffer.limit cai para a quantidade
        //atual de bytes preenchido e mesmo o array tendo 1024 posições
        //nào se consegue colocar mais bytes fora do limit

        System.out.println(buffer.limit());
        buffer.put((byte) 50);
        buffer.put((byte) 60);
        buffer.put((byte) 70);//vai gerar exceção
        System.out.println(Arrays.toString(buffer.array()));

        //para voltar a usar o total usa-se o buffer.clear
    }
}
