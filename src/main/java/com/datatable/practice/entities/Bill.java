package com.datatable.practice.entities;

import jakarta.persistence.*;
import jdk.jfr.Enabled;
import lombok.Data;
import org.hibernate.annotations.EmbeddedColumnNaming;

import java.time.LocalDateTime;

@Entity
@Table(name = "bill")
@Data
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;

    @Column(unique = true, nullable = false)
    private String billOrderId;

    @Column
    private String clientName;

    @Column
    private String clientNumber;

    @Column
    private String productName;

    @Column
    private String productPrice;

    @Column
    private LocalDateTime date;

}
