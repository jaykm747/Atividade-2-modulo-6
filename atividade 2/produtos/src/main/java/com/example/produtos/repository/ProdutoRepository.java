package com.example.produtos.repository;

import com.example.produtos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByDataCriacaoBetween(LocalDateTime inicio, LocalDateTime fim);
}
