package revisao.serializacao;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Month;

import static java.nio.file.StandardOpenOption.*;

public class Main1SerializandoObjectOutputStream {
    public static void main(String[] args) throws IOException {

        Funcionario funcionario = new Funcionario("João",
                LocalDate.of(2005, Month.MARCH, 2),
                new BigDecimal("25000"));

        System.out.println(funcionario);



        Path path = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/serializacao/objetos/serializado.ser");


        //com IO
//        try (var outputStream = new ObjectOutputStream(
//                new FileOutputStream(path.toFile()))) {
//
//            outputStream.writeObject(funcionario);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }


        //com NIO
        try (var outputSream = new ObjectOutputStream(
                Files.newOutputStream(path, WRITE, CREATE, TRUNCATE_EXISTING))) {
            outputSream.writeObject(funcionario);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
