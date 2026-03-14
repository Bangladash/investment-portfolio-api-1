package com.portfolio.investment_portfolio_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssetRequestDTO {

    @NotBlank(message = "O ticker não pode ser vazio")
    @Size(min = 2, max = 10, message = "O ticker deve ter entre 2 e 10 caracteres")
    private String ticker;

    @NotBlank(message = "O nome não pode ser vazio")
    private String name;

    @NotNull(message = "O tipo do ativo não pode ser nulo")
    private String type;
}

