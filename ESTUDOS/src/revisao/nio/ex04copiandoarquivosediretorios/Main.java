package revisao.nio.ex04copiandoarquivosediretorios;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Main {
    public static void main(String[] args) throws IOException {

//        Path base = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex04copiandoarquivosediretorios");
//        Path diretorioFornecedores = base.resolve("docs/contratos/clientes/fornecedores");
//        Files.createDirectories(diretorioFornecedores);

        //criar arquivo
//        Path arquivoContrato = diretorioFornecedores.resolve("contrato-venda.txt");
//        Files.createFile(arquivoContrato);
//        System.out.println("Arquivo contrato criado: " + Files.exists(arquivoContrato));

        //copiar contrato-venda para diretório clientes
        Path arquivoOringem = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex04copiandoarquivosediretorios/docs/contratos/clientes/fornecedores/contrato-venda.txt");
        Path pastaClientes = Path.of("/Users/jadersantos/IdeaProjects/Estudos01/ESTUDOS/src/revisao/nio/ex04copiandoarquivosediretorios/docs/contratos/clientes");
        Path arquivoContratoDestino = pastaClientes.resolve("contrato-venda.txt");//destino dentro da pasta clientes
//        Files.copy(arquivoOringem, arquivoContratoDestino);
        //caso o arquivo já exista e queira fazer a substituição
        Files.copy(arquivoOringem, arquivoContratoDestino, StandardCopyOption.REPLACE_EXISTING);





    }
}
