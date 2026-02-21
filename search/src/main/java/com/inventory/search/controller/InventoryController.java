package com.inventory.search.controller;

import com.inventory.search.dto.InventorySearchRequest;
import com.inventory.search.model.Inventory;
import com.inventory.search.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventories")
@RequiredArgsConstructor
@Validated
public class InventoryController {

        @GetMapping("/Perumal")
        public String test() {
            System.out.println(":) Perumal is with me :) ");
            return ":) Perumal is with me :)";
        }

    private final InventoryService service;

    @GetMapping("/search")
    public Page<Inventory> search(
            @Valid InventorySearchRequest request,
            @PageableDefault(size = 10) Pageable pageable) {

        System.out.println("Hitting in search api");
        return service.search(request, pageable);
    }
    }

