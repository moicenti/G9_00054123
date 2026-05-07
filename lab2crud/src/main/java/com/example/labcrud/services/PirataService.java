package com.example.labcrud.services;

import com.example.labcrud.dto.PirataDTO;
import com.example.labcrud.entity.Pirata;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


public interface PirataService {

    List<Pirata> findAll();

    Pirata findById(UUID id);

    void deleteById(UUID id);

    Pirata create(PirataDTO data);

    Pirata update(UUID id, PirataDTO data);



}
