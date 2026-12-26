package com.example.conflux.service;

import com.example.conflux.entity.Asset;
import com.example.conflux.repository.AssetRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssetService {
    private AssetRepository repository;

    public AssetService(AssetRepository repo) {
        this.repository = repo;
    }

    public Asset createAsset(Asset asset) throws Exception {

        return this.repository.save(asset);

    }

    public Optional<Asset> getAssetById(Long id) {
        return this.repository.findById(id);
    }

    public List<Asset> getAssetByName(String name){
        return this.repository.findByName(name);
    }

    public List<Asset> getAllAssets(){
        return this.repository.findAll(
                Sort.by("code")
        );
    }

    public Optional<Asset> getAssetByCode(String code){
        return this.repository.findByCode(code);
    }
}
