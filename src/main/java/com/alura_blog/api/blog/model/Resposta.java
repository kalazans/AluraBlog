package com.alura_blog.api.blog.model;

import com.alura_blog.api.blog.dto.requisicao.RespostaDTO;
import jakarta.persistence.*;

import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
@Entity
public class Resposta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String mensagem;
    @ManyToOne
    private Topico topico;
    @CreatedDate
    private LocalDateTime dataCriacao;
    @Column(nullable = false)
    private String autor;
    @Column(nullable = false,length = 500)
    private String solucao;

    public Resposta(RespostaDTO respostaDTO,Topico topico){
        this.mensagem = respostaDTO.mensagem();
        this.topico = topico;
        this.dataCriacao = respostaDTO.dataCriacao();
        this.autor = respostaDTO.autor();
        this.solucao = respostaDTO.solucao();
    }
    public Resposta(){}

    public Long getId() {
        return id;
    }

    public String getMensagem() {
        return mensagem;
    }

    public Topico getTopico() {
        return topico;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public String getAutor() {
        return autor;
    }

    public String getSolucao() {
        return solucao;
    }
}
