package revisao.nio.ex06exclusaoarquivosediretorios;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Main {
    public static void main(String[] args) throws IOException {

        Path base = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex06exclusaoarquivosediretorios");
        Path pastaContratos = base.resolve("docs/contratos");
//        Files.createDirectories(pastaContratos);
        Path contratoVenda = pastaContratos.resolve("contrato-venda.txt");
//        Files.createFile(contratoVenda);

        Path contratoVendaFornecedor = base.resolve("docs/fornecedores/contrato-venda.txt");
        Files.createDirectories(contratoVendaFornecedor.getParent());
        //Files.copy(contratoVenda, contratoVendaFornecedor, StandardCopyOption.REPLACE_EXISTING);

        //Excluir
        Files.deleteIfExists(contratoVenda);
        Files.deleteIfExists(pastaContratos);



    }
}
