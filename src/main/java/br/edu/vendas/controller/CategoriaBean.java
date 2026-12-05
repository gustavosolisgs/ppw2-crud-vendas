package br.edu.vendas.controller;

import br.edu.vendas.model.Categoria;
import br.edu.vendas.service.CategoriaService;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class CategoriaBean extends GenericCrud<Categoria, CategoriaService> {

    @Inject
    private CategoriaService service;

    private List<Categoria> opcoesPai = new ArrayList<>();

    @Override
    public Categoria novaEntidade() {
        return new Categoria();
    }

    @Override
    public CategoriaService getService() {
        return service;
    }

    // a lista fica na ordem da árvore (pai e depois as filhas)
    @Override
    public void carregar() {
        super.carregar();
        getEntidades().clear();
        getEntidades().addAll(service.listarHierarquia());
    }

    @Override
    public void novo() {
        super.novo();
        montarOpcoesPai();
    }

    @Override
    public void editar(Categoria categoria) {
        super.editar(categoria);
        montarOpcoesPai();
    }

    // não mostra a própria categoria nem as subcategorias dela como opção de pai
    private void montarOpcoesPai() {
        opcoesPai = new ArrayList<>();
        Categoria atual = getEntidade();
        for (Categoria c : service.listarHierarquia()) {
            if (atual.getId() == null) {
                opcoesPai.add(c);
            } else if (!c.getId().equals(atual.getId()) && !service.ehDescendente(c, atual)) {
                opcoesPai.add(c);
            }
        }
    }

    public List<Categoria> getOpcoesPai() {
        return opcoesPai;
    }
}
