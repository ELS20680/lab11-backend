package com.champsoft.cardatabase.BusinessLayer;

import com.champsoft.cardatabase.DTOs.*;
import com.champsoft.cardatabase.DataAccessLayer.*;
import com.champsoft.cardatabase.Mappers.*;
import com.champsoft.cardatabase.utilities.OwnerNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OwnerService {
    private final OwnerRepository ownerRepository;
    private final CarRepository carRepository;
    private final OwnerMapper ownerMapper;
    private final CarMapper carMapper;

    // GET all owners
    public List<OwnerResponseModel> getAll() {
        return ownerMapper.toResponseList(ownerRepository.findAll());
    }

    // GET one owner by ID
    public OwnerResponseModel getById(Long id) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new OwnerNotFoundException("Owner with given id not found: " + id));
        return ownerMapper.toResponse(owner);
    }

    // CREATE new owner
    public OwnerResponseModel create(OwnerRequestModel req) {
        Owner owner = ownerMapper.toEntity(req);
        Owner saved = ownerRepository.save(owner);
        return ownerMapper.toResponse(saved);
    }

    // UPDATE existing owner
    public OwnerResponseModel update(Long id, OwnerRequestModel req) {
        Owner existing = ownerRepository.findById(id)
                .orElseThrow(() -> new OwnerNotFoundException("Owner with given id not found: " + id));

        existing.setFirstName(req.getFirstName());
        existing.setLastName(req.getLastName());
        existing.setEmail(req.getEmail());
        existing.setPhone(req.getPhone());

        Owner updated = ownerRepository.save(existing);
        return ownerMapper.toResponse(updated);
    }

    // DELETE owner
    public void delete(Long id) {
        if (!ownerRepository.existsById(id)) {
            throw new OwnerNotFoundException("Owner not found with id: " + id);
        }
        ownerRepository.deleteById(id);
    }

    // GET all cars belonging to an owner
    public List<CarResponseModel> getCars(Long id) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new OwnerNotFoundException("Owner with given id not found: " + id));
        return carMapper.toResponseList(carRepository.findByOwner(owner));
    }
}