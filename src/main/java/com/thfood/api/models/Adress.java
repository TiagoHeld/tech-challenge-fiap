package com.thfood.api.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Embeddable
public class Adress {
    @Column(nullable = false, length = 150)
    private String street;
    @Column(nullable = false, length = 15)
    private String number;
    @Column(nullable = false, length = 25)
    private String city;
    @Column(nullable = false, length = 25)
    private String neighborhood;
    @Column(length = 40)
    private String state;
    @Column(nullable = false, length = 15)
    private String zipCode;
}
