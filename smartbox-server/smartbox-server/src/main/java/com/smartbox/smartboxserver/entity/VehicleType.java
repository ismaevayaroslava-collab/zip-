package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "vehicletype")
public class VehicleType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Type_ID")
    private Integer typeId;

    @Column(name = "TypeName", nullable = false, length = 50)
    private String typeName;

    @Column(name = "MinStorageArea", nullable = false, precision = 5, scale = 2)
    private BigDecimal minStorageArea;

    @Column(name = "StorageNotes", columnDefinition = "TEXT")
    private String storageNotes;

    public VehicleType() {
    }

    public VehicleType(String typeName, BigDecimal minStorageArea, String storageNotes) {
        this.typeName = typeName;
        this.minStorageArea = minStorageArea;
        this.storageNotes = storageNotes;
    }

    public Integer getTypeId() { return typeId; }
    public void setTypeId(Integer typeId) { this.typeId = typeId; }

    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }

    public BigDecimal getMinStorageArea() { return minStorageArea; }
    public void setMinStorageArea(BigDecimal minStorageArea) { this.minStorageArea = minStorageArea; }

    public String getStorageNotes() { return storageNotes; }
    public void setStorageNotes(String storageNotes) { this.storageNotes = storageNotes; }
}