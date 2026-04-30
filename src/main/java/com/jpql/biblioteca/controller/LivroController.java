package com.jpql.biblioteca.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jpql.biblioteca.dto.LivroRequest;
import com.jpql.biblioteca.dto.LivroResponse;
import com.jpql.biblioteca.service.LivroService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController {
    

    private final LivroService service;


    @PostMapping
    public ResponseEntity<LivroResponse> create(@RequestBody LivroRequest livroRequest){
        return ResponseEntity.status(201).body(service.create(livroRequest));
    }

    @GetMapping()
    public ResponseEntity<List<LivroResponse>> listAll(){
        return ResponseEntity.status(200).body(service.listAll());
    }

}
