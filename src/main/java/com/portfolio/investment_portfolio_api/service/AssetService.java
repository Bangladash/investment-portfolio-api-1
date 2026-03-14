package com.portfolio.investment_portfolio_api.service;

import com.portfolio.investment_portfolio_api.dto.AssetRequestDTO;
import com.portfolio.investment_portfolio_api.model.AssetModel;
import com.portfolio.investment_portfolio_api.model.enums.AssetType;
import com.portfolio.investment_portfolio_api.repository.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {
    private final AssetRepository assetRepository;

    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public AssetModel create(AssetRequestDTO dto) {
        if (assetRepository.existsByTicker(dto.getTicker())) {
            throw new RuntimeException("Já existe um ativo com esse com esse ticker");
        }
        AssetType type = AssetType.valueOf(dto.getType().toUpperCase());

        AssetModel asset = new AssetModel();
        asset.setTicker(dto.getTicker());
        asset.setName(dto.getName());
        asset.setType(type);

        return assetRepository.save(asset);
    }

    public List<AssetModel> listAll() {
        return assetRepository.findAll();
    }

    public List<AssetModel> listByType(String type) {

        AssetType enumType = AssetType.valueOf(type.toUpperCase());
        return assetRepository.findByType(enumType);
    }

    public AssetModel getById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ativo não existe"));
    }

    public void delete(Long id) {
        if (!assetRepository.existsById(id)) {
            throw new RuntimeException("ativo não existe");
        }
    assetRepository.deleteById(id);
}
}