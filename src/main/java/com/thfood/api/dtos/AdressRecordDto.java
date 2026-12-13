package com.thfood.api.dtos;

public record AdressRecordDto(
        String street,
        String number,
        String city,
        String neighborhood,
        String  state,
        String zipCode
) {
}
