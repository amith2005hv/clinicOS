package com.clinic.management.controller;

import com.clinic.management.entity.Invoice;
import com.clinic.management.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    @Autowired
    private InvoiceRepository invoiceRepository;


    @PostMapping
    public Invoice generateInvoice(@RequestBody Invoice invoice) {
        return invoiceRepository.save(invoice);
    }


    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }


    @PutMapping("/{id}/pay")
    public Invoice markAsPaid(@PathVariable Long id) {

        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));


        invoice.setPaymentStatus("PAID");


        return invoiceRepository.save(invoice);
    }
}