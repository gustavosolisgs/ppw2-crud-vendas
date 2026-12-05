package br.edu.vendas.util;

import br.edu.vendas.util.exception.ErroSistemaException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

// salva/apaga as imagens dos produtos numa pasta fora do projeto
public class ArquivoUtil {

    public static final List<String> EXTENSOES = List.of("jpg", "jpeg", "png", "webp");
    public static final long TAMANHO_MAXIMO = 2 * 1024 * 1024; // 2MB

    private static Path diretorio;

    public static void configurar(String caminho) {
        if (caminho == null || caminho.isBlank()) {
            caminho = System.getProperty("user.home") + "/vendas-uploads";
        }
        diretorio = Paths.get(caminho).toAbsolutePath().normalize();
        try {
            Files.createDirectories(diretorio);
        } catch (IOException ex) {
            System.getLogger(ArquivoUtil.class.getName()).log(System.Logger.Level.ERROR, "Não foi possível criar a pasta de uploads", ex);
        }
    }

    public static Path getDiretorio() {
        if (diretorio == null) {
            configurar(null);
        }
        return diretorio;
    }

    // salva com um nome aleatório (UUID) para não sobrescrever nem aceitar nome com "../"
    public static String salvar(String nomeOriginal, long tamanho, InputStream conteudo) throws ErroSistemaException {
        String extensao = getExtensao(nomeOriginal);
        if (!EXTENSOES.contains(extensao)) {
            throw new ErroSistemaException("Formato não permitido. Envie uma imagem JPG, PNG ou WEBP.");
        }
        if (tamanho > TAMANHO_MAXIMO) {
            throw new ErroSistemaException("A imagem deve ter no máximo 2MB.");
        }
        String nomeArquivo = UUID.randomUUID() + "." + extensao;
        try {
            Files.copy(conteudo, getDiretorio().resolve(nomeArquivo), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException ex) {
            throw new ErroSistemaException("Erro ao gravar a imagem.", ex);
        }
        return nomeArquivo;
    }

    // devolve o arquivo só se ele estiver dentro da pasta de uploads
    public static Path buscar(String nomeArquivo) {
        if (nomeArquivo == null || nomeArquivo.isBlank()) {
            return null;
        }
        Path arquivo = getDiretorio().resolve(nomeArquivo).normalize();
        if (!arquivo.startsWith(getDiretorio()) || !Files.isRegularFile(arquivo)) {
            return null;
        }
        return arquivo;
    }

    public static void excluir(String nomeArquivo) {
        Path arquivo = buscar(nomeArquivo);
        if (arquivo != null) {
            try {
                Files.deleteIfExists(arquivo);
            } catch (IOException ex) {
                System.getLogger(ArquivoUtil.class.getName()).log(System.Logger.Level.WARNING, "Não foi possível apagar " + arquivo, ex);
            }
        }
    }

    private static String getExtensao(String nome) {
        if (nome == null || !nome.contains(".")) {
            return "";
        }
        return nome.substring(nome.lastIndexOf('.') + 1).toLowerCase();
    }
}
