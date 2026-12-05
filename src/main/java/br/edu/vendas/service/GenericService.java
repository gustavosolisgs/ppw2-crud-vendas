package br.edu.vendas.service;

import br.edu.vendas.util.exception.ErroSistemaException;
import java.io.Serializable;
import java.util.List;

// era o GenericLogic do projeto base, renomeei para seguir a camada "service" da atividade
public interface GenericService<E> extends Serializable {

    public void salvar(E entidade) throws ErroSistemaException;

    public void deletar(E entidade) throws ErroSistemaException;

    public List<E> listar();
}
