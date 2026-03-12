package com.lifestyle_.service;
 
import java.util.List;
import com.lifestyle_.dto.*;
 
import com.lifestyle_.dto.StoreDTO;
 
public interface LocationService {
 
    double calculateDistance(Double lat1, Double lon1, Double lat2, Double lon2);
 
    List<StoreDTO> findNearbyStores(Double userLat, Double userLon, double radiusKm);
    List<NearbyStoreProductsDTO> getNearbyStoresWithProducts(
            Double userLat,
            Double userLon,
            double radiusKm
    );
 
}