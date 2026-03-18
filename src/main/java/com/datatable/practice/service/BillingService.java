package com.datatable.practice.service;

import com.datatable.practice.dto.BillRequestDto;
import com.datatable.practice.entities.Bill;

import java.util.List;

public interface BillingService {

    public boolean generateBill(BillRequestDto billRequestDto);

    public List<Bill> getAllBillDetails();
}
