package com.alura_blog.api.blog.model;

import com.alura_blog.api.blog.dto.requisicao.CursoDTO;
import com.alura_blog.api.blog.enums.Categoria;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of="id")
@ToString
@Entity
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Enumerated(EnumType.STRING)
    private Categoria categoria;
    @OneToMany(mappedBy = "curso",fetch = FetchType.EAGER)
    private List<Topico> topico;
    public Curso(){}
    public Curso(CursoDTO cursoDTO){
        this.nome = cursoDTO.nome();
        this.categoria = cursoDTO.categoria();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public List<Topico> getTopico() {
        return topico;
    }
}
