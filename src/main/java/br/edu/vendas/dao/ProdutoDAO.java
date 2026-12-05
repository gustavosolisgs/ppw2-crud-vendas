package br.edu.vendas.dao;

import br.edu.vendas.model.Produto;
import java.util.List;

public class ProdutoDAO extends GenericDAO<Produto> {

    public ProdutoDAO() {
        super(Produto.class);
    }

    @Override
    public List<Produto> listar() {
        return em.createQuery("select p from Produto p join fetch p.marca join fetch p.categoria order by p.nome", Produto.class)
                .getResultList();
    }
}
