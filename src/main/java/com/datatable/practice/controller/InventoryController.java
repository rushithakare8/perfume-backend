package com.datatable.practice.controller;


import com.datatable.practice.dto.InventoryResponseDto;
import com.datatable.practice.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("manage-inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping
    public List<InventoryResponseDto> getInventory(){
        return inventoryService.getInventory();
    }

}
