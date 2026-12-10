package revisao.nio.ex07operacoescomfileswalkfiletree;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

public class Main {
    public static void main(String[] args) throws IOException {

//        Path base = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex07operacoescomfileswalkfiletree");
//
//        Path clientes = base.resolve("docs/contratos/clientes");
//        Path fornecedores = base.resolve("docs/contratos/fornecedores");
//
//        Files.createDirectories(clientes);
//        Files.createDirectories(fornecedores);
//
//        Path contrato002 = clientes.resolve("contrato-002.txt");
//        Path contrato004 = clientes.resolve("contrato-004.txt");
//        Path contrato003 = fornecedores.resolve("contrato-003.txt");
//
//        Files.createFile(contrato002);
//        Files.createFile(contrato004);
//        Files.createFile(contrato003);

        //O caminho normal seria excluir de dentro para fora
        //uma vez que o comando delete não exclui pastas com documentos dentro

        Path docs = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex07operacoescomfileswalkfiletree/docs");
//        Files.delete(docs);// vai lançar uma exceção DirectoryNotEmptyException

        //Para conseguir fazer essa exclusão usa-se o Files.walkFileTree
        //para isso, devemos colocar os parâmetros: 1 - pasta a ser visitada
        //2 - implementar uma classe anônima SompleFileVisitor<>

        Files.walkFileTree(docs, new  SimpleFileVisitor<>() {
            //excluir pastas
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                //return super.visitFile(file, attrs);
                System.out.println("Excluindo arquivo: " + file.getFileName());
                Files.delete(file);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                System.out.println("Excluindo pasta: " + dir.getFileName());
                Files.delete(dir);
                return super.postVisitDirectory(dir, exc);
            }
        });





    }
}
