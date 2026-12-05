package br.edu.vendas.controller;

import br.edu.vendas.model.Categoria;
import br.edu.vendas.model.Marca;
import br.edu.vendas.model.Produto;
import br.edu.vendas.service.CategoriaService;
import br.edu.vendas.service.MarcaService;
import br.edu.vendas.service.ProdutoService;
import br.edu.vendas.util.ArquivoUtil;
import br.edu.vendas.util.exception.ErroSistemaException;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.file.UploadedFile;

@Named
@ViewScoped
public class ProdutoBean extends GenericCrud<Produto, ProdutoService> {

    @Inject
    private ProdutoService service;

    @Inject
    private MarcaService marcaService;

    @Inject
    private CategoriaService categoriaService;

    private List<Marca> marcas = new ArrayList<>();
    private List<Categoria> categorias = new ArrayList<>();

    // guarda a imagem que o produto tinha antes de editar, para apagar se trocar
    private String imagemAntiga;

    @Override
    public Produto novaEntidade() {
        return new Produto();
    }

    @Override
    public ProdutoService getService() {
        return service;
    }

    @Override
    public void novo() {
        super.novo();
        imagemAntiga = null;
        carregarCombos();
    }

    @Override
    public void editar(Produto produto) {
        super.editar(produto);
        imagemAntiga = produto.getCaminhoImagem();
        carregarCombos();
    }

    private void carregarCombos() {
        marcas = new ArrayList<>(marcaService.listarAtivas());
        // se o produto é de uma marca que foi desativada ela continua aparecendo
        Marca marcaAtual = getEntidade().getMarca();
        if (marcaAtual != null && !marcas.contains(marcaAtual)) {
            marcas.add(marcaAtual);
        }
        categorias = categoriaService.listarHierarquia();
    }

    // chamado pelo p:fileUpload assim que o usuário escolhe a imagem
    public void upload(FileUploadEvent event) {
        UploadedFile arquivo = event.getFile();
        try (InputStream in = arquivo.getInputStream()) {
            String nome = ArquivoUtil.salvar(arquivo.getFileName(), arquivo.getSize(), in);
            apagarImagemTemporaria();
            getEntidade().setCaminhoImagem(nome);
            addInfo("Imagem enviada. Clique em salvar para confirmar.");
        } catch (ErroSistemaException ex) {
            addErro(ex);
        } catch (IOException ex) {
            addErro("Não foi possível ler a imagem enviada.");
        }
    }

    public void removerImagem() {
        apagarImagemTemporaria();
        getEntidade().setCaminhoImagem(null);
    }

    // apaga a imagem que foi enviada agora mas ainda não foi salva no banco
    private void apagarImagemTemporaria() {
        String atual = getEntidade().getCaminhoImagem();
        if (atual != null && !atual.equals(imagemAntiga)) {
            ArquivoUtil.excluir(atual);
        }
    }

    @Override
    public void salvar() {
        super.salvar();
        // se salvou (voltou para a listagem) e trocou a imagem, apaga a antiga
        if (getEstadoCrud() == EstadoCrud.LISTAR && imagemAntiga != null
                && !imagemAntiga.equals(getEntidade().getCaminhoImagem())) {
            ArquivoUtil.excluir(imagemAntiga);
        }
    }

    @Override
    public void listar() {
        // clicou em voltar sem salvar: descarta a imagem enviada
        if (getEstadoCrud() != EstadoCrud.LISTAR && getEntidade() != null) {
            apagarImagemTemporaria();
        }
        super.listar();
    }

    public List<Marca> getMarcas() {
        return marcas;
    }

    public List<Categoria> getCategorias() {
        return categorias;
    }
}
