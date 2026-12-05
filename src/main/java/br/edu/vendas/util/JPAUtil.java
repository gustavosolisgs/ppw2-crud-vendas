package br.edu.vendas.util;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

// cria o EntityManager para ser injetado nos DAOs (um por requisição)
@ApplicationScoped
public class JPAUtil {

    private EntityManagerFactory factory;

    private EntityManagerFactory getFactory() {
        if (factory == null) {
            factory = Persistence.createEntityManagerFactory("vendasPU");
        }
        return factory;
    }

    @Produces
    @RequestScoped
    public EntityManager criarEntityManager() {
        return getFactory().createEntityManager();
    }

    public void fecharEntityManager(@Disposes EntityManager em) {
        if (em.isOpen()) {
            em.close();
        }
    }
}
