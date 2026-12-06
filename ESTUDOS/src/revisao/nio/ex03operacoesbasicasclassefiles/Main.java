package revisao.nio.ex03operacoesbasicasclassefiles;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {


        Path principal = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex03operacoesbasicasclassefiles");
//        Path pastaDocs = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex03operacoesbasicasclassefiles",
//                "docs/contratos/fornecedores");
//        Files.createDirectories(pastaDocs);

        //criando diretórios com resolve
        Path pastaFornecedores = principal.resolve("docs/contratos/pastaFornecedores");
        Files.createDirectories(pastaFornecedores);

        //criando pasta com resolve
        Path arquivoContrato = pastaFornecedores.resolve("arquivoContrato.txt");
        Files.createFile(arquivoContrato);
        System.out.println("Arquivo contrato criado: " + Files.exists(arquivoContrato));



    }
}
