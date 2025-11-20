package com.champsoft.cardatabase.PresentationLayer;

import com.champsoft.cardatabase.BusinessLayer.OwnerService;
import com.champsoft.cardatabase.DTOs.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.net.URI;

import java.util.List;

@RestController
@RequestMapping("/owners")
@RequiredArgsConstructor
public class OwnerController {
    private final OwnerService ownerService;
    @GetMapping
    public List<OwnerResponseModel> getAll() { return ownerService.getAll(); }
    @GetMapping("/{id}")
    public OwnerResponseModel getById(@PathVariable Long id) { return ownerService.getById(id); }
    @PostMapping
    public ResponseEntity<OwnerResponseModel> create(@Valid @RequestBody OwnerRequestModel req) {
        var created = ownerService.create(req);
        return ResponseEntity.created(URI.create("/owners/" + created.getId())).body(created);
    }
    @PutMapping("/{id}")
    public OwnerResponseModel update(@PathVariable Long id, @Valid @RequestBody OwnerRequestModel req) {
        return ownerService.update(id, req);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { ownerService.delete(id); }
    @GetMapping("/{id}/cars")
    public List<CarResponseModel> getCars(@PathVariable Long id) { return ownerService.getCars(id); }
}