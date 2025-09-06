package com.example.webflux_practice.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;




@Document(collection = "customers")
public class Customer {

    @Id
    private String custId;
    private String name;
    private long mobileNo;
    private String address;

    public Customer(String custId, String name, long mobileNo, String address) {
        this.custId = custId;
        this.name = name;
        this.mobileNo = mobileNo;
        this.address = address;
    }

    public String getCustId() {
        return custId;
    }

    public void setCustId(String custId) {
        this.custId = custId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(long mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "custId='" + custId + '\'' +
                ", name='" + name + '\'' +
                ", mobileNo=" + mobileNo +
                ", address='" + address + '\'' +
                '}';
    }
}
