package com.example.labcrud.services.impl;

import com.example.labcrud.dto.PirataDTO;
import com.example.labcrud.entity.Pirata;
import com.example.labcrud.repository.PirateRepository;
import com.example.labcrud.services.PirataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PirataServicesIMPL implements PirataService {


    private PirateRepository repository;

    public PirataServicesIMPL(PirateRepository pirataRepository){
        this.repository = pirataRepository;
    }

    @Override
    public List<Pirata> findAll() {
        return repository.findAll();
    }

    @Override
    public Pirata findById(UUID id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    @Override
    public Pirata create(PirataDTO data) {
        Pirata pirata = new Pirata();
        pirata.setIsAlive(data.getIsAlive());
        pirata.setName(data.getName());
        pirata.setCrew(data.getCrew());
        pirata.setBounty(data.getBounty());

      return repository.save(pirata);

    }

    @Override
    public Pirata update(UUID id, PirataDTO data) {
        var pirata = repository.findById(id).orElse(null);
        if (pirata == null) return null;

        pirata.setIsAlive(data.getIsAlive());
        pirata.setName(data.getName());
        pirata.setCrew(data.getCrew());
        pirata.setBounty(data.getBounty());

        return repository.save(pirata);

    }
}
