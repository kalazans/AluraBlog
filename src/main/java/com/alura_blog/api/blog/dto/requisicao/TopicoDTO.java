package com.alura_blog.api.blog.dto.requisicao;

import com.alura_blog.api.blog.enums.Estado;


import java.time.LocalDateTime;

public record TopicoDTO(String titulo, String mensagem, LocalDateTime dataCriacao, Estado estado, String autor,
                        Long cursoId) {
}
