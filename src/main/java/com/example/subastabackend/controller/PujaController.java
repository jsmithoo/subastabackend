package com.example.subastabackend.controller;

import com.example.subastabackend.controller.dto.PujaDto;
import com.example.subastabackend.controller.mapper.PujaMapper;
import com.example.subastabackend.domain.Puja;
import com.example.subastabackend.domain.Subasta;
import com.example.subastabackend.service.PujaService;
import com.example.subastabackend.service.params.PujaUpdateParams;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(value = "*")
@RequestMapping(value = "/api/v1.0/pujas")
@RestController
public class PujaController {

    private final PujaService pujaService;

    public PujaController(PujaService pujaService) {
        this.pujaService = pujaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Puja> findById(@PathVariable(name = "id") Long id){
        return ResponseEntity.ok(pujaService.findById(id));
    }

    @DeleteMapping("/{id}")
    public void deleteById (@PathVariable(name = "id") Long id){
        pujaService.deleteByIdPuja(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PujaDto> updatePuja (@PathVariable(name = "id") Long id,@RequestBody PujaUpdateParams pujaUpdateParams){
        Puja puja = pujaService.updatePuja(id, pujaUpdateParams);
        return ResponseEntity.ok(PujaMapper.map(puja));
    }

    @GetMapping
    public ResponseEntity<List<PujaDto>>  findAllPujas (@RequestParam int offset, @RequestParam int limit){
        List<Puja> pujas = pujaService.findAllPujas(offset,limit);
        return ResponseEntity.ok(PujaMapper.map(pujas));
    }



}
