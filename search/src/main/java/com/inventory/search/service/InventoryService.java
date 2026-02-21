package com.inventory.search.service;

import com.inventory.search.dto.InventorySearchRequest;
import com.inventory.search.model.Inventory;
import com.inventory.search.repository.InventoryRepository;
import com.inventory.search.specification.InventorySpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository repository;

    public Page<Inventory> search(InventorySearchRequest request, Pageable pageable) {

        return repository.findAll(
                InventorySpecification.filter(request),
                pageable
        );
    }
}
