package com.Petshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Petshop.entity.Chip;

public interface ChipRepository extends  JpaRepository<Chip, Long> {

}
