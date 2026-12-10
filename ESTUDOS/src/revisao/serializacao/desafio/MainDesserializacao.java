package revisao.serializacao.desafio;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class MainDesserializacao {
    public static void main(String[] args) {

        Path path = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/serializacao/desafio/objetos/cliente.ser");

        try(ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            Cliente cliente = (Cliente) in.readObject();
            System.out.println(cliente);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
