package com.champsoft.cardatabase.DataAccessLayer;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long>{
    List<Car> findByOwner(Owner owner);

    List<Car> id(Long id);
}