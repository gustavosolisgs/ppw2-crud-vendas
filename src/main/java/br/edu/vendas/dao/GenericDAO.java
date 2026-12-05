package br.edu.vendas.dao;

import br.edu.vendas.util.exception.ErroSistemaException;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.io.Serializable;
import java.util.List;

// DAO genérico com as operações básicas usando o EntityManager do Hibernate
public abstract class GenericDAO<E> implements Serializable {

    @Inject
    protected EntityManager em;

    private final Class<E> classe;

    public GenericDAO(Class<E> classe) {
        this.classe = classe;
    }

    public void salvar(E entidade, Long id) throws ErroSistemaException {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (id == null) {
                em.persist(entidade);
            } else {
                em.merge(entidade);
            }
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new ErroSistemaException("Erro ao salvar " + classe.getSimpleName().toLowerCase() + ".", ex);
        }
    }

    public void excluir(Long id) throws ErroSistemaException {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            E entidade = em.find(classe, id);
            if (entidade != null) {
                em.remove(entidade);
            }
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new ErroSistemaException("Erro ao excluir " + classe.getSimpleName().toLowerCase() + ".", ex);
        }
    }

    public E buscarPorId(Long id) {
        return em.find(classe, id);
    }

    public List<E> listar() {
        return em.createQuery("select e from " + classe.getSimpleName() + " e order by e.nome", classe)
                .getResultList();
    }
}
