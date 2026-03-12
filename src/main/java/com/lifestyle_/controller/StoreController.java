package com.lifestyle_.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lifestyle_.dto.StoreDTO;
import com.lifestyle_.request.CreateStoreRequest;
import com.lifestyle_.service.StoreService;

@RestController
@RequestMapping("/api/stores")
public class StoreController {

    @Autowired
    private StoreService storeService;

    @PostMapping("/{ownerId}")
    public StoreDTO registerStore(
            @PathVariable Long ownerId,
            @RequestBody CreateStoreRequest request) {

        return storeService.registerStore(ownerId, request);
    }
}