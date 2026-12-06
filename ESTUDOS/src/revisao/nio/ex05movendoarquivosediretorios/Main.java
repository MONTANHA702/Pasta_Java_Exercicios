package revisao.nio.ex05movendoarquivosediretorios;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Main {
    public static void main(String[] args) throws IOException {

        Path base = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex05movendoarquivosediretorios");

        Path clientes = base.resolve("docs/contratos/clientes");
        Path fornecedores = base.resolve("docs/contratos/fornecedores");


        //mover arquivo contrato-venda
        Path arquivoOrigem = fornecedores.resolve("contrato-venda.txt");
        Path arquivoDestino = clientes.resolve(arquivoOrigem.getFileName());

        //Files.move(arquivoOrigem, arquivoDestino);
        Files.move(arquivoOrigem, arquivoDestino, StandardCopyOption.REPLACE_EXISTING);




    }
}
