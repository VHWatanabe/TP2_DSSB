package com.infnet.TP2_DSSB.api.dto;

import java.math.BigDecimal;

public record ProdutoResponse(
        Long id, String nome, String categoria, BigDecimal preco, Integer estoque, String sku
) {}
