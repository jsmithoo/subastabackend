package com.example.subastabackend.controller;

import com.example.subastabackend.controller.dto.PujaDto;
import com.example.subastabackend.controller.dto.SubastaDto;
import com.example.subastabackend.controller.dto.UserDto;
import com.example.subastabackend.controller.mapper.PujaMapper;
import com.example.subastabackend.controller.mapper.SubastaMapper;
import com.example.subastabackend.controller.mapper.UserMapper;
import com.example.subastabackend.domain.Puja;
import com.example.subastabackend.domain.Subasta;
import com.example.subastabackend.domain.User;
import com.example.subastabackend.service.SubastaService;
import com.example.subastabackend.service.params.PujaCreationParams;
import com.example.subastabackend.service.params.SubastaUpdateParams;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(value = "*")
@RequestMapping("api/v1.0/subasta")
@RestController
public class SubastaController {

   private final SubastaService subastaService;

    public SubastaController(SubastaService subastaService) {
        this.subastaService = subastaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subasta> findById (@PathVariable(name = "id") Long id){
        return ResponseEntity.ok(subastaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<SubastaDto> save (@RequestBody SubastaDto subastaDto){
        Subasta subasta = subastaService.save(SubastaMapper.map(subastaDto));
        return new ResponseEntity<>(SubastaMapper.map(subasta), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public void deleteById (@PathVariable(name = "id") Long id){
        subastaService.deleteById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubastaDto> updateSubasta (@PathVariable Long id, @RequestBody SubastaUpdateParams subastaUpdateParams){
        Subasta subasta = subastaService.updateSubasta(id,subastaUpdateParams);
        return ResponseEntity.ok(SubastaMapper.map(subasta));
    }

    @GetMapping("/{id}/pujas")
    public ResponseEntity<List<PujaDto>> getPujasBySubasta (@PathVariable Long id){
        List<Puja> pujas = subastaService.getPujasBySubasta(id);
        return ResponseEntity.ok(PujaMapper.map(pujas));
    }

    @GetMapping("/{id}/users")
    public ResponseEntity<List<UserDto>> getListUserForSubasta (@PathVariable Long id){
        List <User> users = subastaService.getListUserForSubasta(id);
        return ResponseEntity.ok(UserMapper.map(users));
    }

    @GetMapping
    public ResponseEntity<List<SubastaDto>> findAllSubastas (@RequestParam int offset, @RequestParam int limit){
        List<Subasta> subastas =subastaService.findAllSubastas(offset, limit);
        return ResponseEntity.ok(SubastaMapper.map(subastas));
    }

    @GetMapping("/{id}/last-puja")
    public ResponseEntity<PujaDto> getLastPuja (@PathVariable Long id ){
        Puja pujaBigMont = subastaService.getLastPuja(id);
        return ResponseEntity.ok(PujaMapper.map(pujaBigMont));
    }

    @PostMapping("/{id}/pujas")
    public ResponseEntity<PujaDto> addPuja (@RequestBody PujaCreationParams pujaCreationParams, @PathVariable Long id){
        String username = SecurityContextHolder.getContext().getAuthentication().getDetails().toString();
        pujaCreationParams.setUsername(username);
        Puja puja = subastaService.addPuja( pujaCreationParams, id);
        return new ResponseEntity<>(PujaMapper.map(puja), HttpStatus.CREATED);
    }


}
