package br.edu.vendas.controller;

import br.edu.vendas.service.GenericService;
import br.edu.vendas.util.JSFUtil;
import br.edu.vendas.util.exception.ErroSistemaException;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

// classe genérica do projeto base, adicionei o excluir e o carregamento da lista ao abrir a página
public abstract class GenericCrud<E, S extends GenericService<E>> extends JSFUtil {

    private E entidade;
    private List<E> entidades = new ArrayList<>();
    private List<E> entidadesFiltradas;
    private EstadoCrud estadoCrud = EstadoCrud.LISTAR;

    public enum EstadoCrud {
        CRIAR,
        ATUALIZAR,
        LISTAR
    }

    @PostConstruct
    public void init() {
        carregar();
    }

    public void novo() {
        entidade = novaEntidade();
        estadoCrud = EstadoCrud.CRIAR;
    }

    public void editar(E entidade) {
        this.entidade = entidade;
        estadoCrud = EstadoCrud.ATUALIZAR;
    }

    public void salvar() {
        try {
            getService().salvar(entidade);
            addInfo("Salvo com sucesso");
            estadoCrud = EstadoCrud.LISTAR;
            carregar();
        } catch (ErroSistemaException ex) {
            addErro(ex);
        } catch (Exception ex) {
            addErro("Erro geral no sistema.");
            System.getLogger(GenericCrud.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void excluir(E entidade) {
        try {
            getService().deletar(entidade);
            addInfo("Excluído com sucesso");
            carregar();
        } catch (ErroSistemaException ex) {
            addErro(ex);
        } catch (Exception ex) {
            addErro("Erro geral no sistema.");
            System.getLogger(GenericCrud.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void listar() {
        if (!estadoCrud.equals(EstadoCrud.LISTAR)) {
            estadoCrud = EstadoCrud.LISTAR;
            return;
        }
        carregar();
        if (entidades == null || entidades.isEmpty()) {
            addAviso("Nenhum item encontrado.");
        }
    }

    public void carregar() {
        entidades = getService().listar();
        entidadesFiltradas = null;
    }

    public E getEntidade() {
        return entidade;
    }

    public List<E> getEntidades() {
        return entidades;
    }

    public List<E> getEntidadesFiltradas() {
        return entidadesFiltradas;
    }

    public void setEntidadesFiltradas(List<E> entidadesFiltradas) {
        this.entidadesFiltradas = entidadesFiltradas;
    }

    public EstadoCrud getEstadoCrud() {
        return estadoCrud;
    }

    public abstract E novaEntidade();

    public abstract S getService();
}
