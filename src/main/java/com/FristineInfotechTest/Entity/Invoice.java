package com.FristineInfotechTest.Entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String invoiceNumber;
    private String clientName;
    private Double amount;
    private LocalDate dueDate;
    private String status;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private ProjectProposal project;
}
