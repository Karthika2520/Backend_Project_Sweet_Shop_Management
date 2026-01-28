// package com.examly.springapp.model;

// import com.examly.springapp.repository.WarehouseRepo;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

// @Entity

// public class StockEntry
// {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private long stockEntryId;
//     private int quantity;
//     @ManyToOne
//     @JoinColumn(name = "productId", nullable = false)
//     private Product product;

    
//     @ManyToOne
//     @JoinColumn(name = "warehouseId", nullable = false)
//     private Warehouse warehouse;
//     public StockEntry()
//     {

//     }
    

//     public long getStockEntryId() {
//         return stockEntryId;
//     }
// public StockEntry(int quantity, Product product, WarehouseRepo warehouse) {
//         this.quantity = quantity;
//         this.product = product;
//         this.warehouse = warehouse;
//     }


  

//     public void setStockEntryId(long stockEntryId) {
//         this.stockEntryId = stockEntryId;
//     }


//     public int getQuantity() {
//         return quantity;
//     }


//     public void setQuantity(int quantity) {
//         this.quantity = quantity;
//     }


//     public Product getProduct() {
//         return product;
//     }


//     public void setProduct(Product product) {
//         this.product = product;
//     }


//     public WarehouseRepo getWarehouse() {
//         return warehouse;
//     }


//     public void setWarehouse(WarehouseRepo warehouse) {
//         this.warehouse = warehouse;
//     }
// }
// package com.examly.springapp.model;



// import jakarta.persistence.*;

//  @Entity
// public class StockEntry {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private long stockEntryId;

//     private int quantity;

//     @ManyToOne
//     @JoinColumn(name = "product_id", nullable = false)
//     private Product product;

//     @ManyToOne
//     @JoinColumn(name = "warehouse_id", nullable = false)
//     private Warehouse warehouse; 

//     public StockEntry() { }

//     public StockEntry(int quantity, Product product, Warehouse warehouse) {
//         this.quantity = quantity;
//         this.product = product;
//         this.warehouse = warehouse;
//     }

//     // getters and setters
//     public long getStockEntryId() { return stockEntryId; }
//     public void setStockEntryId(long stockEntryId) { this.stockEntryId = stockEntryId; }

//     public int getQuantity() { return quantity; }
//     public void setQuantity(int quantity) { this.quantity = quantity; }

//     public Product getProduct() { return product; }
//     public void setProduct(Product product) { this.product = product; }

//     public Warehouse getWarehouse() { return warehouse; }
//     public void setWarehouse(Warehouse warehouse) { this.warehouse = warehouse; }
//}
package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class StockEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long stockEntryId;

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "productId", nullable = false)
    private Product product;

    @ManyToOne
    @JoinColumn(name = "warehouseId", nullable = false)
    private Warehouse warehouse;

    public StockEntry() {
    }

    public StockEntry(int quantity, Product product, Warehouse warehouse) {
        this.quantity = quantity;
        this.product = product;
        this.warehouse = warehouse;
    }

    public long getStockEntryId() {
        return stockEntryId;
    }

    public void setStockEntryId(long stockEntryId) {
        this.stockEntryId = stockEntryId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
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

