package com.Petshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Petshop.entity.Pet;  

public interface PetRepository extends JpaRepository<Pet, Long> {

}
