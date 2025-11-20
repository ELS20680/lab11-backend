package com.champsoft.cardatabase.Mappers;

import com.champsoft.cardatabase.DTOs.*;
import com.champsoft.cardatabase.DataAccessLayer.Owner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OwnerMapper {

    public OwnerResponseModel toResponse(Owner owner) {
        return new OwnerResponseModel(
                owner.getId(),
                owner.getFirstName(),
                owner.getLastName(),
                owner.getEmail(),
                owner.getPhone()
        );
    }

    public List<OwnerResponseModel> toResponseList(List<Owner> owners) {
        return owners.stream()
                .map(this::toResponse)
                .toList();
    }

    public Owner toEntity(OwnerRequestModel req) {
        Owner owner = new Owner();
        owner.setFirstName(req.getFirstName());
        owner.setLastName(req.getLastName());
        owner.setEmail(req.getEmail());
        owner.setPhone(req.getPhone());
        owner.setUsername(req.getUsername());
        owner.setPassword(req.getPassword());
        return owner;
    }
}
