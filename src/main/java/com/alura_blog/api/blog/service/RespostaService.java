package com.alura_blog.api.blog.service;

import com.alura_blog.api.blog.dto.requisicao.RespostaDTO;
import com.alura_blog.api.blog.dto.resposta.RespostaResponse;
import com.alura_blog.api.blog.model.Resposta;
import com.alura_blog.api.blog.model.Topico;
import com.alura_blog.api.blog.repository.RespostaRepository;
import com.alura_blog.api.blog.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RespostaService {
    @Autowired
    private RespostaRepository respostaRepository;
    @Autowired
    private TopicoRepository topicoRepository;

    public RespostaResponse criarResposta(RespostaDTO respostaDTO){
        Optional<Topico> topico = this.topicoRepository.findById(respostaDTO.idTopico());
        Resposta resposta = new Resposta(respostaDTO,topico.get());
        return new RespostaResponse(this.respostaRepository.save(resposta));
    }
    public RespostaResponse acharRespostaPorId(Long id){
        Optional<Resposta> resposta = this.respostaRepository.findById(id);
        return new RespostaResponse(resposta.get());
    }
}
