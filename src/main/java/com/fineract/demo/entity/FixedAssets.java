package com.fineract.demo.entity;

import jakarta.persistence.*;

import java.time.Duration;
import java.time.LocalDate;

@Table(name = "Fixed_Assets")
@Entity
public class FixedAssets {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String assetsName;
    private String category;
    private Integer assetsAmount;
    private Duration duration;
    private LocalDate purchasedDate;
    private String branch;
    private LocalDate lastDepositDate;
    private String status;

    public FixedAssets() {
    }

    public FixedAssets(Integer id, String assetsName, String category, Integer assetsAmount, Duration duration, LocalDate purchasedDate, String branch, LocalDate lastDepositDate, String status) {
        this.id = id;
        this.assetsName = assetsName;
        this.category = category;
        this.assetsAmount = assetsAmount;
        this.duration = duration;
        this.purchasedDate = purchasedDate;
        this.branch = branch;
        this.lastDepositDate = lastDepositDate;
        this.status = status;
    }

    public String getAssetsName() {
        return assetsName;
    }

    public Integer getAssetsAmount() {
        return assetsAmount;
    }

    public Duration getDuration() {
        return duration;
    }

    public LocalDate getPurchasedDate() {
        return purchasedDate;
    }

    public String getBranch() {
        return branch;
    }

    public LocalDate getLastDepositDate() {
        return lastDepositDate;
    }

    public String getStatus() {
        return status;
    }
}
