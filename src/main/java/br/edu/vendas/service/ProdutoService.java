package br.edu.vendas.service;

import br.edu.vendas.dao.ProdutoDAO;
import br.edu.vendas.model.Produto;
import br.edu.vendas.util.ArquivoUtil;
import br.edu.vendas.util.exception.ErroSistemaException;
import jakarta.inject.Inject;
import java.util.List;

public class ProdutoService implements GenericService<Produto> {

    @Inject
    private ProdutoDAO dao;

    @Override
    public void salvar(Produto produto) throws ErroSistemaException {
        produto.setNome(produto.getNome().trim());
        dao.salvar(produto, produto.getId());
    }

    @Override
    public void deletar(Produto produto) throws ErroSistemaException {
        dao.excluir(produto.getId());
        // apaga a imagem também para não ficar arquivo sobrando
        ArquivoUtil.excluir(produto.getCaminhoImagem());
    }

    @Override
    public List<Produto> listar() {
        return dao.listar();
    }
}
