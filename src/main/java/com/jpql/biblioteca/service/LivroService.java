package com.jpql.biblioteca.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.jpql.biblioteca.dto.LivroRequest;
import com.jpql.biblioteca.dto.LivroResponse;
import com.jpql.biblioteca.mapper.LivroMapper;
import com.jpql.biblioteca.model.Livro;
import com.jpql.biblioteca.repository.LivroRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LivroService {


    private final LivroMapper mapper;
    private final LivroRepository repository;


    public LivroResponse create (LivroRequest livroRequest){

        Livro livro = mapper.toEntity(livroRequest);
        Livro livroSalvo = repository.save(livro);
        LivroResponse livroResponse = mapper.toResponse(livroSalvo);

        return livroResponse;
    }

    public List<LivroResponse> listAll(){
        List<Livro> livros = repository.findAll();
        List<LivroResponse> livroResponses = new ArrayList<>();

        for (Livro l: livros){
            livroResponses.add(mapper.toResponse(l));
        }
        return livroResponses;
    }
    
}
