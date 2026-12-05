package br.edu.vendas.converter;

import br.edu.vendas.dao.CategoriaDAO;
import br.edu.vendas.model.Categoria;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

// converte o id que vem do selectOneMenu para o objeto Categoria
@FacesConverter(value = "categoriaConverter", managed = true)
public class CategoriaConverter implements Converter<Categoria> {

    @Inject
    private CategoriaDAO dao;

    @Override
    public Categoria getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return dao.buscarPorId(Long.valueOf(value));
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Categoria categoria) {
        if (categoria == null || categoria.getId() == null) {
            return "";
        }
        return categoria.getId().toString();
    }
}
