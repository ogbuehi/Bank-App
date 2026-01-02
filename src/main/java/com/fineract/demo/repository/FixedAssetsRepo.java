package com.fineract.demo.repository;

import com.fineract.demo.entity.FixedAssets;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FixedAssetsRepo extends JpaRepository<FixedAssets, Integer> {
}
