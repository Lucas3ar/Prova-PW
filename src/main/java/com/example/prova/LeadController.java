package com.example.prova;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;
import java.io.PrintWriter;

@Controller
public class LeadController {

    @GetMapping("/lead")
    public void showForm(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        String leadPath = request.getContextPath() + "/lead";
        boolean showSuccess = "1".equals(request.getParameter("success"));

        try (PrintWriter out = response.getWriter()) {
            out.println("<!doctype html>");
            out.println("<html lang=\"pt-BR\">");
            out.println("<head>");
            out.println("  <meta charset=\"UTF-8\">");
            out.println("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
            out.println("  <title>Cadastro de Lead</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("  <h1>Cadastro de Contato</h1>");
            if (showSuccess) {
                out.println("  <p style=\"color: green;\">Email cadastrado com sucesso.</p>");
            }
            out.println("  <form method=\"post\" action=\"" + leadPath + "\">");
            out.println("    <label for=\"email\">Email:</label>");
            out.println("    <input id=\"email\" name=\"email\" type=\"email\" required>");
            out.println("    <button type=\"submit\">Enviar</button>");
            out.println("  </form>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @PostMapping("/lead")
    public void saveLead(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String email = request.getParameter("email");
        System.out.println("Lead salvo: " + email);

        response.sendRedirect(request.getContextPath() + "/lead?success=1");
    }
}
