package com.FristineInfotechTest.Bean1;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InvoiceBean {
    private Long id;
    private String invoiceNumber;
    private String clientName;
    private Double amount;
    private LocalDate dueDate;
    private String status;
    private Long projectId;
}
