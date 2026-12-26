package com.example.conflux.controller;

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
    private AssetService service;

    public AssetController(AssetService svc) {
        this.service = svc;
    }

    @PostMapping("/create")
    public ResponseEntity<String> saveAsset(
            @RequestBody Asset asset) {
        try {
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
    public ResponseEntity<List<Asset>> getAllAsset(
            @RequestParam(value = "name" , required = false) String name
    ){
        if(name != null){
            return ResponseEntity.ok(this.service.getAssetByName(name));
        }else{
            return ResponseEntity.ok(this.service.getAllAssets());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Asset> getAssestById(
            @PathVariable("id") Long id
    ){
        Optional<Asset> asset = this.service.getAssetById(id);
        if(asset.isPresent()) return ResponseEntity.ok(asset.get());
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<Asset> getAssestById(
            @PathVariable(value = "code") String code
    ){
        Optional<Asset> asset = this.service.getAssetByCode(code);
        if(asset.isPresent()) return ResponseEntity.ok(asset.get());
        return ResponseEntity.notFound().build();
    }



}
