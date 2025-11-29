package com.kodilla.hibernate.task;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Entity
@Table(name = "TASKS_FINANCIALS")
public class TaskFinancialDetails {

    private int id;
    private BigDecimal price;
    private boolean paid;
    private Task task; // relacja do Task

    public TaskFinancialDetails() {
    }

    public TaskFinancialDetails(BigDecimal price, boolean paid) {
        this.price = price;
        this.paid = paid;
    }

    @Id
    @GeneratedValue
    @NotNull
    @Column(name = "FINANCIAL_ID", unique = true)
    public int getId() {
        return id;
    }

    @NotNull
    @Column(name = "PRICE")
    public BigDecimal getPrice() {
        return price;
    }

    @NotNull
    @Column(name = "PAID")
    public boolean isPaid() {
        return paid;
    }

    // Właściciel relacji jest po stronie TaskFinancialDetails
    @OneToOne(mappedBy = "taskFinancialDetails", cascade = CascadeType.ALL)
    public Task getTask() {
        return task;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public void setTask(Task task) {
        this.task = task;
    }
}
