package com.lifestyle_.service.impl;
 
import java.util.ArrayList;

import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.lifestyle_.dto.*;
import com.lifestyle_.entity.Product;
import com.lifestyle_.entity.Store;
import com.lifestyle_.repository.StoreRepository;
import com.lifestyle_.service.LocationService;
 
@Service
public class LocationServiceImpl implements LocationService {
 
    @Autowired
    private StoreRepository storeRepository;
 
    @Override
    public double calculateDistance(Double lat1, Double lon1, Double lat2, Double lon2) {
 
        final int EARTH_RADIUS_KM = 6371;
 
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
 
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
 
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
 
        return EARTH_RADIUS_KM * c;
    }
 
    @Override
    public List<StoreDTO> findNearbyStores(Double userLat, Double userLon, double radiusKm) {
 
        List<Store> stores = storeRepository.findAll();
 
        List<StoreDTO> nearbyStores = new ArrayList<>();
 
        for (Store store : stores) {
 
            double distance = calculateDistance(
                    userLat,
                    userLon,
                    store.getLatitude(),
                    store.getLongitude()
            );
 
            if (distance <= radiusKm) {
 
                StoreDTO dto = new StoreDTO();
 
                dto.setStoreId(store.getStoreId());
                dto.setStoreName(store.getStoreName());
                dto.setAddress(store.getAddress());
                dto.setLatitude(store.getLatitude());
                dto.setLongitude(store.getLongitude());
                dto.setContactNumber(store.getContactNumber());
 
                nearbyStores.add(dto);
            }
        }
 
        return nearbyStores;
    }
    @Override
    public List<NearbyStoreProductsDTO> getNearbyStoresWithProducts(
            Double userLat,
            Double userLon,
            double radiusKm) {
     
        List<Store> stores = storeRepository.findAll();
     
        List<NearbyStoreProductsDTO> result = new ArrayList<>();
     
        for (Store store : stores) {
     
            double distance = calculateDistance(
                    userLat,
                    userLon,
                    store.getLatitude(),
                    store.getLongitude());
     
            if (distance <= radiusKm) {
     
                NearbyStoreProductsDTO dto = new NearbyStoreProductsDTO();
     
                dto.setStoreId(store.getStoreId());
                dto.setStoreName(store.getStoreName());
                dto.setAddress(store.getAddress());
     
                List<ProductDTO> productDTOs = new ArrayList<>();
     
                for (Product product : store.getProducts()) {
     
                    ProductDTO p = new ProductDTO();
     
                    p.setProductId(product.getProductId());
                    p.setProductName(product.getProductName());
                    p.setPrice(product.getPrice());
                    p.setCategory(product.getCategory());
                    p.setQuantity(product.getQuantity());
     
                    productDTOs.add(p);
                }
     
                dto.setProducts(productDTOs);
     
                result.add(dto);
            }
        }
     
        return result;
    }
}
 