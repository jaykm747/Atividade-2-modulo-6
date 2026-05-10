package com.example.produtos.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProdutoResponse {

    private Long id;
    private String nome;
    private BigDecimal preco;
    private LocalDateTime dataCriacao;

    public ProdutoResponse() {}

    public ProdutoResponse(Long id, String nome, BigDecimal preco, LocalDateTime dataCriacao) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.dataCriacao = dataCriacao;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
}