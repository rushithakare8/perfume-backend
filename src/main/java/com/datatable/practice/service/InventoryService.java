package com.datatable.practice.service;

import com.datatable.practice.dto.InventoryResponseDto;

import java.util.List;

public interface InventoryService {

    List<InventoryResponseDto> getInventory();
}
