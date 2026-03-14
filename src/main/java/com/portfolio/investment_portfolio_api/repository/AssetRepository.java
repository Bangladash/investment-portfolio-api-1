package com.portfolio.investment_portfolio_api.repository;

import com.portfolio.investment_portfolio_api.model.AssetModel;
import com.portfolio.investment_portfolio_api.model.enums.AssetType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

import java.lang.ScopedValue;
import java.util.List;

public interface AssetRepository extends JpaRepository<AssetModel, Long> {
    List<AssetModel> findByType(AssetType type);

    boolean existsByTicker(@NotBlank(message = "O ticker não pode ser vazio") @Size(min = 2, max = 10, message = "O ticker deve ter entre 2 e 10 caracteres") String ticker);


}

