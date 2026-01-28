package com.examly.springapp.model;

import jakarta.persistence.*;
@Entity
public class StockMovement {

 @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long movementId;

private int quantity;
private String movementType;

    @ManyToOne
    @JoinColumn(name = "productId", nullable = false)
    private Product product;

    @ManyToOne
    @JoinColumn(name = "warehouseId", nullable = false)
    private Warehouse warehouse;
    public StockMovement()
    {

    }
    public StockMovement(int quantity, String movementType, Product product, Warehouse warehouse) {
        this.quantity = quantity;
        this.movementType = movementType;
        this.product = product;
        this.warehouse = warehouse;
    }


    public Long getMovementId() {
        return movementId;
    }

    public void setMovementId(Long movementId) {
        this.movementId = movementId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getMovementType() {
        return movementType;
    }

    public void setMovementType(String movementType) {
        this.movementType = movementType;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }


}