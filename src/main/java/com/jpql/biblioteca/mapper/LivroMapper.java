package com.jpql.biblioteca.mapper;

import org.springframework.stereotype.Component;

import com.jpql.biblioteca.dto.LivroRequest;
import com.jpql.biblioteca.dto.LivroResponse;
import com.jpql.biblioteca.model.Livro;

@Component
public class LivroMapper {
 
    public Livro toEntity(LivroRequest livroRequest){
        return new Livro(
            livroRequest.titulo(),
            livroRequest.isbn(),
            livroRequest.preco(),
            livroRequest.dataPublicacao(),
            livroRequest.categoria()
            );
    }

    public LivroResponse toResponse(Livro livro){
        return new LivroResponse(
            livro.getId(),
            livro.getTitulo(),
            livro.getIsbn(),
            livro.getPreco(),
            livro.getDataPublicacao(),
            livro.getCategoria()
        );
    }

}
