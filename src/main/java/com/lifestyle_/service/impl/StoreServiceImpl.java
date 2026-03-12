package com.lifestyle_.service.impl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lifestyle_.dto.StoreDTO;
import com.lifestyle_.entity.Store;
import com.lifestyle_.entity.User;
import com.lifestyle_.repository.StoreRepository;
import com.lifestyle_.repository.UserRepository;
import com.lifestyle_.request.CreateStoreRequest;
import com.lifestyle_.service.StoreService;

@Service
public class StoreServiceImpl implements StoreService {

    @Autowired
    private StoreRepository storeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public StoreDTO registerStore(Long ownerId, CreateStoreRequest request) {

        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        Store store = new Store();

        store.setStoreName(request.getStoreName());
        store.setAddress(request.getAddress());
        store.setLatitude(request.getLatitude());
        store.setLongitude(request.getLongitude());
        store.setContactNumber(request.getContactNumber());

        store.setOwner(owner);
        store.setActive(true);
        store.setCreatedAt(LocalDateTime.now());

        Store savedStore = storeRepository.save(store);

        StoreDTO dto = new StoreDTO();
        dto.setStoreId(savedStore.getStoreId());
        dto.setStoreName(savedStore.getStoreName());
        dto.setAddress(savedStore.getAddress());
        dto.setLatitude(savedStore.getLatitude());
        dto.setLongitude(savedStore.getLongitude());
        dto.setContactNumber(savedStore.getContactNumber());

        return dto;
    }
}