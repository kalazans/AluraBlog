package com.alura_blog.api.blog.dto.requisicao;

import java.time.LocalDateTime;

public record RespostaDTO(String mensagem, Long idTopico, LocalDateTime dataCriacao,String autor, String solucao) {
}
