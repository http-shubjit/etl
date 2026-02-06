package com.example.etl.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Entity
@Data
@XmlRootElement(name = "expenseRecord") // This allows the XML reader to identify the data
public class EmployeeExpense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key for your Database

    private String empId;
    private Double expense;
    private String purchaseItem;
}