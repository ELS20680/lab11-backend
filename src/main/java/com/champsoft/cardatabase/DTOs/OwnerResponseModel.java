package com.champsoft.cardatabase.DTOs;

import lombok.*;

@Getter
@Setter
public class OwnerResponseModel {
    Long id;
    String firstName;
    String lastName;
    String email;
    String phone;

    public OwnerResponseModel(Long id, String firstName, String lastName, String email, String phone) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }
}
