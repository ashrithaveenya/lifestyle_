package com.lifestyle_.controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lifestyle_.dto.NearbyStoreProductsDTO;
import com.lifestyle_.dto.StoreDTO;
import com.lifestyle_.service.LocationService;
 
@RestController
@RequestMapping("/api/location")
public class LocationController {
 
    @Autowired
    private LocationService locationService;
 
    @GetMapping("/nearby-stores")
    public List<StoreDTO> findNearbyStores(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam(defaultValue = "5") double radius
    ) {
 
        return locationService.findNearbyStores(latitude, longitude, radius);
    }
    @GetMapping("/nearby-store-products")
    public List<NearbyStoreProductsDTO> getNearbyStoresWithProducts(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam(defaultValue = "5") double radius) {
     
        return locationService.getNearbyStoresWithProducts(latitude, longitude, radius);
    }
}