package com.simha.expense_management.entity;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "expenses")
public class Expenses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String title;
    private BigDecimal amount;
    private LocalDateTime expense_date;

    public long getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public LocalDateTime getExpense_date(){
        return expense_date;
    }


    public void setId(long id){
        this.id = id;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public void setExpense_date(LocalDateTime expense_date){
        this.expense_date =expense_date;
    }

}
