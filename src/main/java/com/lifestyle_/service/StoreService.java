package com.lifestyle_.service;

import com.lifestyle_.dto.StoreDTO;
import com.lifestyle_.request.CreateStoreRequest;

public interface StoreService {

    StoreDTO registerStore(Long ownerId, CreateStoreRequest request);

}