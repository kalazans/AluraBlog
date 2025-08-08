package com.alura_blog.api.blog.controller;

import com.alura_blog.api.blog.dto.requisicao.RespostaDTO;
import com.alura_blog.api.blog.dto.resposta.RespostaResponse;
import com.alura_blog.api.blog.service.RespostaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/resposta")
public class RespostaController {
    @Autowired
    private RespostaService respostaService;
    @PostMapping("/post")
    public RespostaResponse criarResposta(@RequestBody RespostaDTO respostaDTO){

        return this.respostaService.criarResposta(respostaDTO);
    }
    @GetMapping("/get/{respostaId}")
    public RespostaResponse acharRespostaPorId(@PathVariable("respostaId") Long id){
        return this.respostaService.acharRespostaPorId(id);
    }

}
