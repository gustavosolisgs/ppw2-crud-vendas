package br.edu.vendas.util;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

// lê a pasta de uploads configurada no web.xml quando a aplicação sobe
@WebListener
public class ConfiguracaoListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ArquivoUtil.configurar(sce.getServletContext().getInitParameter("diretorio.uploads"));
    }
}
