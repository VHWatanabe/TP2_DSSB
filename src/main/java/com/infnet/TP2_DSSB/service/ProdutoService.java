package com.infnet.TP2_DSSB.service;

import com.infnet.TP2_DSSB.api.dto.ProdutoRequest;
import com.infnet.TP2_DSSB.api.dto.ProdutoResponse;
import com.infnet.TP2_DSSB.api.mapper.ProdutoMapper;
import com.infnet.TP2_DSSB.core.NotFoundException;
import com.infnet.TP2_DSSB.domain.Produto;
import com.infnet.TP2_DSSB.domain.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository repository;

    public List<ProdutoResponse> listar() {
        return repository.findAll().stream()
                .map(ProdutoMapper::toResponse)
                .toList();
    }

    public ProdutoResponse buscarPorId(Long id) {
        var prod = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado: id=" + id));
        return ProdutoMapper.toResponse(prod);
    }

    @Transactional
    public ProdutoResponse criar(ProdutoRequest req) {
        if (repository.existsBySku(req.sku())) {
            throw new DataIntegrityViolationException("SKU já existente: " + req.sku());
        }
        Produto saved = repository.save(ProdutoMapper.toEntity(req));
        return ProdutoMapper.toResponse(saved);
    }

    @Transactional
    public ProdutoResponse atualizar(Long id, ProdutoRequest req) {
        var atual = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado: id=" + id));

        if (!atual.getSku().equals(req.sku()) && repository.existsBySku(req.sku())) {
            throw new DataIntegrityViolationException("SKU já existente: " + req.sku());
        }

        atual.setNome(req.nome());
        atual.setCategoria(req.categoria());
        atual.setPreco(req.preco());
        atual.setEstoque(req.estoque());
        atual.setSku(req.sku());

        return ProdutoMapper.toResponse(repository.save(atual));
    }

    @Transactional
    public void remover(Long id) {
        var atual = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado: id=" + id));
        repository.delete(atual);
    }
}