package com.thfood.api.models;

import jakarta.persistence.Embeddable;

@Embeddable
public class Adress {
    private String street;
    private String number;
    private String city;
    private String neighborhood;
    private String state;
    private String zipCode;
}
