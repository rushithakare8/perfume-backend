package com.datatable.practice.serviceImpl;


import com.datatable.practice.dao.BillRepository;
import com.datatable.practice.dto.BillRequestDto;
import com.datatable.practice.entities.Bill;
import com.datatable.practice.service.BillingService;
import com.datatable.practice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class BillServiceImpl implements BillingService {

    @Autowired
    private BillRepository billRepository;

//    @Autowired
//    private WhatsappService whatsappService;

    @Autowired
    private ProductService productService;

    @Override
    public boolean generateBill(BillRequestDto billreq)  {
        Bill bill = new Bill();
        bill.setBillOrderId("ORD-" + UUID.randomUUID().toString().substring(0, 8));
        bill.setClientName(billreq.getCustomerName());
        bill.setClientNumber(billreq.getCustomerNumber());
        bill.setProductName(billreq.getProductName());
        bill.setProductPrice(billreq.getPrice().toString());
        bill.setDate(LocalDateTime.now()); // store current date & time

        billRepository.save(bill);

        String message =
                "🌸 *Welcome to SulAra Perfume Shop* 🌸\n\n" +
                        "Dear " + bill.getClientName() + ",\n\n" +
                        "Thank you for choosing *SulAra Perfume Shop*.\n" +
                        "We are delighted to serve you 💐\n\n" +
                        "━━━━━━━━━━━━━━━━\n" +
                        "🧾 *BILL DETAILS*\n" +
                        "━━━━━━━━━━━━━━━━\n" +
                        "🆔 Order ID   : " + bill.getBillOrderId() + "\n" +
                        "👤 Customer  : " + bill.getClientName() + "\n" +
                        "📱 Mobile    : " + bill.getClientNumber() + "\n" +
                        "🧴 Product   : " + bill.getProductName() + "\n" +
                        "💰 Price     : ₹" + bill.getProductPrice() + "\n" +
                        "📅 Date      : " + bill.getDate() + "\n\n" +
                        "━━━━━━━━━━━━━━━━\n" +
                        "✨ *We Appreciate Your Trust* ✨\n" +
                        "━━━━━━━━━━━━━━━━\n\n" +
                        "For any support or queries, feel free to contact us.\n" +
                        "We look forward to serving you again 😊\n\n" +
                        "🌺 *SulAra Perfume Shop*";

        String number = "+91"+ bill.getClientNumber();
//        whatsappService.sendBill(number, message);

        productService.reduceStock(
                billreq.getProductCode(),
                1
        );

        System.out.println(number);
        return true;
    }

    @Override
    public List<Bill> getAllBillDetails() {
        return billRepository.findAll();
    }
}
