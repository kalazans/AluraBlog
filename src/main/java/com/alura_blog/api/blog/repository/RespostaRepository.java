package com.alura_blog.api.blog.repository;

import com.alura_blog.api.blog.model.Resposta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RespostaRepository extends JpaRepository<Resposta,Long> {
}
