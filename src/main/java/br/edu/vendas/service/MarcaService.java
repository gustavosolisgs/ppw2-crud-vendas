package br.edu.vendas.service;

import br.edu.vendas.dao.MarcaDAO;
import br.edu.vendas.model.Marca;
import br.edu.vendas.util.exception.ErroSistemaException;
import jakarta.inject.Inject;
import java.util.List;

public class MarcaService implements GenericService<Marca> {

    @Inject
    private MarcaDAO dao;

    @Override
    public void salvar(Marca marca) throws ErroSistemaException {
        marca.setNome(marca.getNome().trim());
        if (dao.existeNome(marca.getNome(), marca.getId())) {
            throw new ErroSistemaException("Já existe uma marca com o nome \"" + marca.getNome() + "\".");
        }
        dao.salvar(marca, marca.getId());
    }

    @Override
    public void deletar(Marca marca) throws ErroSistemaException {
        long produtos = dao.contarProdutos(marca.getId());
        if (produtos > 0) {
            throw new ErroSistemaException("A marca possui " + produtos + " produto(s) cadastrado(s). "
                    + "Se não quiser mais usar, desative a marca.");
        }
        dao.excluir(marca.getId());
    }

    @Override
    public List<Marca> listar() {
        return dao.listar();
    }

    public List<Marca> listarAtivas() {
        return dao.listarAtivas();
    }
}
