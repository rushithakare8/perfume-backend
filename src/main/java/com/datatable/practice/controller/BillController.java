package com.datatable.practice.controller;

import com.datatable.practice.dto.BillRequestDto;
import com.datatable.practice.entities.Bill;
import com.datatable.practice.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cashier")
public class BillController {

    @Autowired
    private BillingService billingService;


    @PostMapping("/billGenerate")
    public boolean generateBill(@RequestBody BillRequestDto billRequestDto){
        return billingService.generateBill(billRequestDto);
    }

    @GetMapping("/bills")
    public List<Bill> getAllBills() {
        return billingService.getAllBillDetails();
    }

}
