package com.inventory.search.repository;

import com.inventory.search.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface InventoryRepository extends
        JpaRepository<Inventory, Long>,
        JpaSpecificationExecutor<Inventory> {
}
