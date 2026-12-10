package revisao.serializacao;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Month;

import static java.nio.file.StandardOpenOption.*;

public class Main3SerializandoComTransient {
    public static void main(String[] args) throws IOException, ClassNotFoundException {


        Funcionario funcionario = new Funcionario("João",
                LocalDate.of(2005, Month.MARCH, 2),
                new BigDecimal("25000"));

        System.out.println(funcionario);



        Path path = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/serializacao/objetos/serializado-transient.ser");


        //com NIO
        try (var outputSream = new ObjectOutputStream(
                Files.newOutputStream(path, WRITE, CREATE, TRUNCATE_EXISTING))) {
            outputSream.writeObject(funcionario);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
