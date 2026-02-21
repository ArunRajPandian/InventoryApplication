package com.inventory.search.specification;

import com.inventory.search.dto.InventorySearchRequest;
import com.inventory.search.model.Inventory;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class InventorySpecification {

    public static Specification<Inventory> filter(InventorySearchRequest request) {

        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (request.getName() != null)
                predicates.add(cb.like(cb.lower(root.get("name")),
                        "%" + request.getName().toLowerCase() + "%"));

            if (request.getCategory() != null)
                predicates.add(cb.equal(root.get("category"), request.getCategory()));

            if (request.getMinPrice() != null)
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), request.getMinPrice()));

            if (request.getMaxPrice() != null)
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), request.getMaxPrice()));

            if (request.getMinStock() != null)
                predicates.add(cb.greaterThanOrEqualTo(root.get("stock"), request.getMinStock()));

            if (request.getExpiryBefore() != null)
                predicates.add(cb.lessThanOrEqualTo(root.get("expiryDate"), request.getExpiryBefore()));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
