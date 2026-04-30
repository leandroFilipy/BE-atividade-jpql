package com.jpql.biblioteca.dto;

import java.sql.Date;

public record LivroRequest (
    String titulo,
    String isbn,
    double preco,
    Date dataPublicacao,
    String categoria
){
    
}
