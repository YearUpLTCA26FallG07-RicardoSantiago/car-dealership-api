package com.pluralsight.dealership.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Dealership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int dealershipId;

    private String name;

    private String address;

    private String number;

    public Dealership(String name, String address, String number) {
        this.name = name;
        this.address = address;
        this.number = number;
    }

    public Dealership() {

    }

    public int getDealershipId() {
        return dealershipId;
    }

    public void setDealershipId(int dealershipId) {
        this.dealershipId = dealershipId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
