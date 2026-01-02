package com.fineract.demo.controller;


import com.fineract.demo.entity.FixedAssets;
import com.fineract.demo.repository.FixedAssetsRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/fixed_assets/")
@RestController
public class FixedAssetsController {
    private FixedAssetsRepo fixedAssetsRepo;

    public FixedAssetsController(FixedAssetsRepo fixedAssetsRepo) {
        this.fixedAssetsRepo = fixedAssetsRepo;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addFixedAssets(@RequestBody FixedAssets fixedAssets) {
        fixedAssetsRepo.save(fixedAssets);
        return ResponseEntity.ok("Entry saved successfully");
    }

    @GetMapping("/all")
    public void viewFixedAssets(){
        fixedAssetsRepo.findAll();
    }
}
