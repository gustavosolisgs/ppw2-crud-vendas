package br.edu.vendas.service;

import br.edu.vendas.dao.CategoriaDAO;
import br.edu.vendas.model.Categoria;
import br.edu.vendas.util.exception.ErroSistemaException;
import jakarta.inject.Inject;
import java.util.ArrayList;
import java.util.List;

public class CategoriaService implements GenericService<Categoria> {

    @Inject
    private CategoriaDAO dao;

    @Override
    public void salvar(Categoria categoria) throws ErroSistemaException {
        categoria.setNome(categoria.getNome().trim());

        // não pode escolher ela mesma ou uma subcategoria dela como pai (formaria um ciclo)
        if (categoria.getId() != null) {
            Categoria pai = categoria.getCategoriaPai();
            while (pai != null) {
                if (pai.getId().equals(categoria.getId())) {
                    throw new ErroSistemaException("A categoria pai não pode ser a própria categoria nem uma subcategoria dela.");
                }
                pai = pai.getCategoriaPai();
            }
        }
        dao.salvar(categoria, categoria.getId());
    }

    @Override
    public void deletar(Categoria categoria) throws ErroSistemaException {
        if (dao.contarSubcategorias(categoria.getId()) > 0) {
            throw new ErroSistemaException("Não é possível excluir \"" + categoria.getNome()
                    + "\" porque ela possui subcategorias. Exclua ou mova as subcategorias primeiro.");
        }
        long produtos = dao.contarProdutos(categoria.getId());
        if (produtos > 0) {
            throw new ErroSistemaException("Não é possível excluir \"" + categoria.getNome()
                    + "\" porque existem " + produtos + " produto(s) nessa categoria.");
        }
        dao.excluir(categoria.getId());
    }

    @Override
    public List<Categoria> listar() {
        return dao.listar();
    }

    // devolve a lista na ordem da árvore: cada pai seguido das suas filhas
    public List<Categoria> listarHierarquia() {
        List<Categoria> todas = dao.listar();
        List<Categoria> resultado = new ArrayList<>();
        adicionarFilhas(null, todas, resultado);
        return resultado;
    }

    private void adicionarFilhas(Categoria pai, List<Categoria> todas, List<Categoria> resultado) {
        for (Categoria c : todas) {
            boolean ehFilha = (pai == null && c.getCategoriaPai() == null)
                    || (pai != null && c.getCategoriaPai() != null && c.getCategoriaPai().getId().equals(pai.getId()));
            if (ehFilha) {
                resultado.add(c);
                adicionarFilhas(c, todas, resultado);
            }
        }
    }

    // verifica se "possivelFilha" está abaixo de "categoria" na árvore
    public boolean ehDescendente(Categoria possivelFilha, Categoria categoria) {
        Categoria pai = possivelFilha.getCategoriaPai();
        while (pai != null) {
            if (pai.getId().equals(categoria.getId())) {
                return true;
            }
            pai = pai.getCategoriaPai();
        }
        return false;
    }

    public Categoria buscarPorId(Long id) {
        return dao.buscarPorId(id);
    }
}
