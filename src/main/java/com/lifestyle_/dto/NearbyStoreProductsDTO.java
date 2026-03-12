package com.lifestyle_.dto;
 
import java.util.List;
 
public class NearbyStoreProductsDTO {
 
    private Long storeId;
    private String storeName;
    private String address;
 
    private List<ProductDTO> products;
 
    public Long getStoreId() {
        return storeId;
    }
 
    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }
 
    public String getStoreName() {
        return storeName;
    }
 
    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }
 
    public String getAddress() {
        return address;
    }
 
    public void setAddress(String address) {
        this.address = address;
    }
 
    public List<ProductDTO> getProducts() {
        return products;
    }
 
    public void setProducts(List<ProductDTO> products) {
        this.products = products;
    }
}