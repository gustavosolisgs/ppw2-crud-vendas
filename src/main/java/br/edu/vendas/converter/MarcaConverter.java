package br.edu.vendas.converter;

import br.edu.vendas.dao.MarcaDAO;
import br.edu.vendas.model.Marca;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

// converte o id que vem do selectOneMenu para o objeto Marca
@FacesConverter(value = "marcaConverter", managed = true)
public class MarcaConverter implements Converter<Marca> {

    @Inject
    private MarcaDAO dao;

    @Override
    public Marca getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return dao.buscarPorId(Long.valueOf(value));
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Marca marca) {
        if (marca == null || marca.getId() == null) {
            return "";
        }
        return marca.getId().toString();
    }
}
