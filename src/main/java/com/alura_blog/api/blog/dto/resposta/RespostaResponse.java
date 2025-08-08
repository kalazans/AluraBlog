package com.alura_blog.api.blog.dto.resposta;

import com.alura_blog.api.blog.model.Resposta;

import java.time.LocalDateTime;

public record RespostaResponse(Long idResposta,String mensagem, Long idTopico, LocalDateTime dataCriacao, String autor, String solucao) {

    public RespostaResponse(Resposta resposta){
        this(resposta.getId(),resposta.getMensagem(),resposta.getTopico().getId(),resposta.getDataCriacao(),resposta.getAutor(),resposta.getSolucao());
    }
}
