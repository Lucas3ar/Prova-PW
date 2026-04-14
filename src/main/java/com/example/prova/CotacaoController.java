package com.example.prova;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;

@Controller
public class CotacaoController {

    @GetMapping({"/cotacao", "/cotação", "/cotaçao"})
    public void cotacao(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String accept = request.getHeader("Accept");

        if (accept == null || !accept.contains("application/json")) {
            response.setStatus(HttpServletResponse.SC_NOT_ACCEPTABLE);
            return;
        }

        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"moeda\":\"BRL\",\"valor\":5.10}");
    }
}