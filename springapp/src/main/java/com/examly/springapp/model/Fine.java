package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Fine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long fineId;

    private double amount;

    @OneToOne
    @JoinColumn(name = "borrowId")
    private Borrow borrow;

    public Fine(){

    }

    public Fine(long fineId,double amount,Borrow borrow){
        this.fineId = fineId;
        this.amount = amount;
        this.borrow = borrow;
    }

    public long getFineId(){
        return fineId;
    }
    public void setFineId(long fineId){
        this.fineId = fineId;        
    }

    public double getAmount(){
        return amount;
    }

    public void setAmount(double amount){
        this.amount = amount;
    }

    public Borrow getBorrow(){
        return borrow;
    }
    public void setBorrow(Borrow borrow){
        this.borrow = borrow;
    }
}