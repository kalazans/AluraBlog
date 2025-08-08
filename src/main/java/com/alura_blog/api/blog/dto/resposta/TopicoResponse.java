package com.alura_blog.api.blog.dto.resposta;

import com.alura_blog.api.blog.enums.Categoria;
import com.alura_blog.api.blog.enums.Estado;
import com.alura_blog.api.blog.model.Topico;

import java.time.LocalDateTime;

public record TopicoResponse(String titulo, String mensagem, LocalDateTime dataCriacao, Estado estado, String autor,
                             Long cursoId, String nome, Categoria categoria) {
    public TopicoResponse(Topico topico){
        this(topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getEstado(),topico.getAutor()
                ,topico.getCurso().getId(),
                topico.getCurso().getNome(),
                topico.getCurso().getCategoria());
    }
}
