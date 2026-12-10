package revisao.serializacao;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import static java.nio.file.StandardOpenOption.READ;


public class Main2DesserializandoObjectInputStream {
    public static void main(String[] args) throws IOException {



        Path path = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/serializacao/objetos/serializado.ser");

        try (var inputStream = new ObjectInputStream(Files.newInputStream(path, READ))) {
            Funcionario funcionario = (Funcionario) inputStream.readObject();
            System.out.println(funcionario);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
