package br.edu.vendas.dao;

import br.edu.vendas.model.Marca;
import java.util.List;

public class MarcaDAO extends GenericDAO<Marca> {

    public MarcaDAO() {
        super(Marca.class);
    }

    // usado para não deixar cadastrar duas marcas com o mesmo nome
    public boolean existeNome(String nome, Long idIgnorar) {
        Long total = em.createQuery("select count(m) from Marca m where lower(m.nome) = lower(:nome) "
                + "and (:id is null or m.id <> :id)", Long.class)
                .setParameter("nome", nome.trim())
                .setParameter("id", idIgnorar)
                .getSingleResult();
        return total > 0;
    }

    public List<Marca> listarAtivas() {
        return em.createQuery("select m from Marca m where m.ativo = true order by m.nome", Marca.class)
                .getResultList();
    }

    public long contarProdutos(Long idMarca) {
        return em.createQuery("select count(p) from Produto p where p.marca.id = :id", Long.class)
                .setParameter("id", idMarca)
                .getSingleResult();
    }
}
