package com.example.conflux.common.mapper;

import com.example.conflux.common.dto.AssetResponse;
import com.example.conflux.common.dto.CreateAssetRequest;
import com.example.conflux.entity.Asset;
import org.springframework.stereotype.Component;

@Component
public class AssetMapper implements BaseMapper<Asset, CreateAssetRequest, AssetResponse> {

    @Override
    public Asset toEntity(CreateAssetRequest reqDTO){
        Asset asset = new Asset();
        asset.setCode(reqDTO.code());
        asset.setName(reqDTO.name());
        return asset;
    }

    @Override
    public AssetResponse toDTO(Asset entity) {
        return new AssetResponse(
                entity.getId(),
                entity.getName(),
                entity.getCode()
        );
    }
}
