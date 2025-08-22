package com.infnet.TP2_DSSB.api.mapper;

import com.infnet.TP2_DSSB.api.dto.ProdutoRequest;
import com.infnet.TP2_DSSB.api.dto.ProdutoResponse;
import com.infnet.TP2_DSSB.domain.Produto;

public final class ProdutoMapper {
    private ProdutoMapper() {}

    public static Produto toEntity(ProdutoRequest r) {
        return Produto.builder()
                .nome(r.nome())
                .categoria(r.categoria())
                .preco(r.preco())
                .estoque(r.estoque())
                .sku(r.sku())
                .build();
    }

    public static ProdutoResponse toResponse(Produto p) {
        return new ProdutoResponse(
                p.getId(), p.getNome(), p.getCategoria(), p.getPreco(), p.getEstoque(), p.getSku()
        );
    }
}