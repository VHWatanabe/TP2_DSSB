package com.infnet.TP2_DSSB.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProdutoRequest(
        @NotBlank @Size(min = 2, max = 120) String nome,
        @NotBlank @Size(min = 2, max = 80)  String categoria,
        @NotNull  @DecimalMin("0.0") @Digits(integer = 12, fraction = 2) BigDecimal preco,
        @NotNull  @Min(0) Integer estoque,
        @NotBlank @Size(min = 3, max = 40)  String sku
) {}
