package com.lifestyle_.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.lifestyle_.entity.Store;

public interface StoreRepository extends JpaRepository<Store, Long> {

    List<Store> findByOwnerUserId(Long ownerId);

}