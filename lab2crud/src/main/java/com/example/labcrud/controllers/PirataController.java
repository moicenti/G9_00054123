package com.example.labcrud.controllers;

import com.example.labcrud.dto.PirataDTO;
import com.example.labcrud.entity.Pirata;
import com.example.labcrud.services.PirataService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pirata")
@AllArgsConstructor
public class PirataController {
    private PirataService pirataService;

    @PostMapping("/create")
    public ResponseEntity<Pirata> createProduct(@RequestBody PirataDTO data){
        var response = pirataService.create(data);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Pirata>> getAllPirates(){
        var list = pirataService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }
    @GetMapping("/find/{id}")
    public ResponseEntity<Pirata> getPirataID(@PathVariable UUID id){
        var data = pirataService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(data);

    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePirata(@PathVariable UUID id){
        pirataService.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("Borrado exitosamente");
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Pirata> updateProduct(@PathVariable UUID id, @RequestBody PirataDTO data){
        var update = pirataService.update(id,data);
        return ResponseEntity.status(HttpStatus.OK).body(update);
    }


}
