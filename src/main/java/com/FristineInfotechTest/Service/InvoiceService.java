package com.FristineInfotechTest.Service;

import java.util.List;

import com.FristineInfotechTest.Entity.Invoice;

public interface InvoiceService {

    Invoice saveInvoice(Invoice invoice);

    List<Invoice> getAllInvoices();

    Invoice getInvoiceById(Long id);

    Invoice updateInvoice(Long id, Invoice invoiceDetails);

    void deleteInvoice(Long id);
}
