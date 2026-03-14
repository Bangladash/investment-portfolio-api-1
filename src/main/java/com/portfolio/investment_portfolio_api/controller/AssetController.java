package com.portfolio.investment_portfolio_api.controller;


import com.portfolio.investment_portfolio_api.dto.AssetRequestDTO;
import com.portfolio.investment_portfolio_api.model.AssetModel;
import com.portfolio.investment_portfolio_api.service.AssetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assets")
public class AssetController {
    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }
@PostMapping
    public ResponseEntity<AssetModel> create(
        @RequestBody @Valid AssetRequestDTO dto) {
        AssetModel asset = assetService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(asset);
}
@GetMapping
public ResponseEntity<List<AssetModel>> listAll(
@RequestParam(required = false) String type) {

        if (type != null) {
            return ResponseEntity.ok(assetService.listByType(type));
        }
        return ResponseEntity.ok(assetService.listAll());
}
@GetMapping("/{id}")
public ResponseEntity<AssetModel> getById(@PathVariable Long id) {
        return ResponseEntity.ok(assetService.getById(id));
}
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {
        assetService.delete(id);
        return ResponseEntity.noContent().build();
}

}
