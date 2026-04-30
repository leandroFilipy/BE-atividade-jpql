package com.jpql.biblioteca.dto;

import java.sql.Date;

public record LivroResponse(
    long id,
    String titulo,
    String isbn,
    double preco,
    Date dataPublicacao,
    String categoria
) {
    
}
