package com.FristineInfotechTest.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.FristineInfotechTest.Entity.Invoice;

public interface InvoiceRepo extends JpaRepository<Invoice, Long> {
}
