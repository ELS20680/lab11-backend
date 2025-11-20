package com.champsoft.cardatabase.DTOs;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
public class OwnerSummary {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
}
