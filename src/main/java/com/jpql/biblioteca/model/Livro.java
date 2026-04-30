package com.jpql.biblioteca.model;

import java.sql.Date;
import java.util.List;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Livro {
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String titulo;
    private String isbn;
    private double preco;
    private Date dataPublicacao;
    private String categoria;

    @ManyToMany
    private List<Autor> autores;

    @ManyToOne
    private Editora editora;

    public Livro(String titulo, String isbn, double preco, Date dataPublicacao, String categoria) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.preco = preco;
        this.dataPublicacao = dataPublicacao;
        this.categoria = categoria;
    }

    
}
