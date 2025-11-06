package com.hcl.food_app.DTO;

import java.time.LocalDate;
import java.util.List;

public class OrderDTO {
    private String address;

    public OrderDTO() {}

    public OrderDTO(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}