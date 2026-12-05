package br.edu.vendas.controller;

import br.edu.vendas.model.Produto;
import br.edu.vendas.service.CategoriaService;
import br.edu.vendas.service.MarcaService;
import br.edu.vendas.service.ProdutoService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// números que aparecem na página inicial
@Named
@ViewScoped
public class IndexBean implements Serializable {

    @Inject
    private MarcaService marcaService;

    @Inject
    private CategoriaService categoriaService;

    @Inject
    private ProdutoService produtoService;

    private int totalMarcas;
    private int totalCategorias;
    private int totalProdutos;
    private List<Produto> estoqueBaixo = new ArrayList<>();

    @PostConstruct
    public void init() {
        totalMarcas = marcaService.listar().size();
        totalCategorias = categoriaService.listar().size();
        List<Produto> produtos = produtoService.listar();
        totalProdutos = produtos.size();
        for (Produto p : produtos) {
            if (p.getQuantidadeEstoque() < 5) {
                estoqueBaixo.add(p);
            }
        }
    }

    public int getTotalMarcas() {
        return totalMarcas;
    }

    public int getTotalCategorias() {
        return totalCategorias;
    }

    public int getTotalProdutos() {
        return totalProdutos;
    }

    public List<Produto> getEstoqueBaixo() {
        return estoqueBaixo;
    }
}
