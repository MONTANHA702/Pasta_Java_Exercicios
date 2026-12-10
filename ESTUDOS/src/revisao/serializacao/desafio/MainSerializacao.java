package revisao.serializacao.desafio;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;

public class MainSerializacao {
    public static void main(String[] args) {

        Endereco endereco = new Endereco("Rua das Ameixas", "1000", "Centro");
        Cliente cliente = new Cliente("João da Silva", endereco, new BigDecimal("100000"));

        System.out.println(cliente);

        Path path = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/serializacao/desafio/objetos/cliente.ser");

        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(path))) {
            out.writeObject(cliente);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
