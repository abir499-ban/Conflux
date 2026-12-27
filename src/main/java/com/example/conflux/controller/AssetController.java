package com.example.conflux.controller;

import com.example.conflux.common.dto.AssetResponse;
import com.example.conflux.common.dto.CreateAssetRequest;
import com.example.conflux.common.mapper.AssetMapper;
import com.example.conflux.entity.Asset;
import com.example.conflux.service.AssetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/conflux/v1/asset")
public class AssetController {
    private final AssetService service;
    private final AssetMapper mapper;

    public AssetController(AssetService svc, AssetMapper mapper) {
        this.service = svc;
        this.mapper = mapper;
    }

    @PostMapping("/create")
    public ResponseEntity<String> saveAsset(
            @RequestBody CreateAssetRequest payload) {
        try {
            Asset asset = this.mapper.toEntity(payload);
            Asset savedAsset = this.service.createAsset(asset);
            return ResponseEntity.status(HttpStatus.CREATED).body("Asset with id %s".formatted(savedAsset.getId()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    "Asset could not be created"
            );
        }
    }

    @GetMapping()
    public ResponseEntity<List<AssetResponse>> getAllAsset(
            @RequestParam(value = "name" , required = false) String name
    ){

        List<Asset> fetchedAssets = name != null ? this.service.getAssetByName(name) : this.service.getAllAssets();
        List<AssetResponse> res = fetchedAssets.stream().map(x->this.mapper.toDTO(x)).toList();
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssetResponse> getAssestById(
            @PathVariable("id") Long id
    ){
        Optional<Asset> asset = this.service.getAssetById(id);
        if(asset.isPresent()) return ResponseEntity.ok(this.mapper.toDTO(asset.get()));
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<AssetResponse> getAssestById(
            @PathVariable(value = "code") String code
    ){
        Optional<Asset> asset = this.service.getAssetByCode(code);
        if(asset.isPresent()) return ResponseEntity.ok(this.mapper.toDTO(asset.get()));
        return ResponseEntity.notFound().build();
    }



}
