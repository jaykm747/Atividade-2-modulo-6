package com.example.produtos.service;

import com.example.produtos.dto.ProdutoPatchRequest;
import com.example.produtos.dto.ProdutoRequest;
import com.example.produtos.dto.ProdutoResponse;
import com.example.produtos.model.Produto;
import com.example.produtos.exception.ProdutoNaoEncontradoException;
import com.example.produtos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<ProdutoResponse> listarTodos(LocalDateTime inicio, LocalDateTime fim) {
        List<Produto> produtos;
        if (inicio != null && fim != null) {
            produtos = repository.findByDataCriacaoBetween(inicio, fim);
        } else {
            produtos = repository.findAll();
        }
        return produtos.stream().map(this::toResponse).toList();
    }

    public ProdutoResponse buscarPorId(Long id) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
        return toResponse(produto);
    }

    public ProdutoResponse criar(ProdutoRequest request) {
        Produto produto = new Produto();
        produto.setNome(request.getNome());
        produto.setPreco(request.getPreco());
        produto.setDataCriacao(LocalDateTime.now());
        return toResponse(repository.save(produto));
    }

    public ProdutoResponse atualizar(Long id, ProdutoPatchRequest request) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
        if (request.getNome() != null) produto.setNome(request.getNome());
        if (request.getPreco() != null) produto.setPreco(request.getPreco());
        return toResponse(repository.save(produto));
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ProdutoNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }

    private ProdutoResponse toResponse(Produto p) {
        return new ProdutoResponse(p.getId(), p.getNome(), p.getPreco(), p.getDataCriacao());
    }
}