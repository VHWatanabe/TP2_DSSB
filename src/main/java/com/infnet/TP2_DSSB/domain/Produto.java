package com.infnet.TP2_DSSB.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(
        name = "produtos",
        uniqueConstraints = @UniqueConstraint(name = "uk_produto_sku", columnNames = "sku")
)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 2, max = 120)
    private String nome;

    @NotBlank
    @Size(min = 2, max = 80)
    private String categoria;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    @Digits(integer = 12, fraction = 2)
    private BigDecimal preco;

    @NotNull
    @Min(0)
    private Integer estoque;

    @NotBlank
    @Size(min = 3, max = 40)
    private String sku;
}
