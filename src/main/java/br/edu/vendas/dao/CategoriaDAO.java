package br.edu.vendas.dao;

import br.edu.vendas.model.Categoria;
import java.util.List;

public class CategoriaDAO extends GenericDAO<Categoria> {

    public CategoriaDAO() {
        super(Categoria.class);
    }

    // traz todas as categorias já com a categoria pai carregada,
    // assim dá pra montar o caminho (Pai > Filha) sem LazyInitializationException
    @Override
    public List<Categoria> listar() {
        return em.createQuery("select c from Categoria c left join fetch c.categoriaPai order by c.nome", Categoria.class)
                .getResultList();
    }

    public long contarSubcategorias(Long idCategoria) {
        return em.createQuery("select count(c) from Categoria c where c.categoriaPai.id = :id", Long.class)
                .setParameter("id", idCategoria)
                .getSingleResult();
    }

    public long contarProdutos(Long idCategoria) {
        return em.createQuery("select count(p) from Produto p where p.categoria.id = :id", Long.class)
                .setParameter("id", idCategoria)
                .getSingleResult();
    }
}
