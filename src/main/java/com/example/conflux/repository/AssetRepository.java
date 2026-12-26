package com.example.conflux.repository;

import com.example.conflux.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssetRepository extends JpaRepository<Asset,Long > {
    Optional<Asset> findByCode(String code);
    List<Asset> findByName(String name);
}
