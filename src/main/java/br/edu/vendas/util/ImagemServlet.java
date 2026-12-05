package br.edu.vendas.util;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// mostra as imagens dos produtos: /imagens/nome-do-arquivo.png
// (parecido com o HelloServlet do projeto base, mas lendo da pasta de uploads)
@WebServlet(name = "ImagemServlet", urlPatterns = {"/imagens/*"})
public class ImagemServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nome = request.getPathInfo() == null ? null : request.getPathInfo().substring(1);
        Path arquivo = ArquivoUtil.buscar(nome);
        if (arquivo == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        String tipo = getServletContext().getMimeType(arquivo.getFileName().toString());
        response.setContentType(tipo != null ? tipo : "application/octet-stream");
        response.setContentLengthLong(Files.size(arquivo));
        response.setHeader("Cache-Control", "max-age=86400");
        Files.copy(arquivo, response.getOutputStream());
    }
}
