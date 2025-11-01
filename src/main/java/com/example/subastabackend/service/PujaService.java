package com.example.subastabackend.service;

import com.example.subastabackend.domain.Puja;
import com.example.subastabackend.domain.PujaCreationParams;
import com.example.subastabackend.exception.NotFoundException;
import com.example.subastabackend.repository.PujaJpaRepository;
import com.example.subastabackend.repository.SubastaJpaRepository;
import com.example.subastabackend.repository.UserJpaRepository;
import com.example.subastabackend.service.params.PujaUpdateParams;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class PujaService {

    private final PujaJpaRepository pujaJpaRepository;
    private final SubastaJpaRepository subastaJpaRepository;
    private final UserJpaRepository userJpaRepository;

    public Puja findById (Long id){
        return pujaJpaRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(Puja.class.getSimpleName(), id.toString()));
    }

    public Puja savePuja (PujaCreationParams creationParams){
        Puja puja = Puja.builder()
                .subasta(subastaJpaRepository.getReferenceById(creationParams.getIdSubasta()))
                .offerDate(LocalDateTime.now())
                .montOffer(creationParams.getPrice())
                .user(userJpaRepository.getReferenceById(creationParams.getIdUser()))
                .build();
        return pujaJpaRepository.save(puja);
    }

    public void deleteByIdPuja (Long id){
        pujaJpaRepository.findById(id).ifPresentOrElse((puja) -> pujaJpaRepository.deleteById(id),
                () -> {
                    throw new NotFoundException(Puja.class.getSimpleName(), id.toString());
                });
    }

    public Puja updatePuja (Long id, PujaUpdateParams pujaUpdateParams){
        Puja pujaToUpdate = pujaJpaRepository.findById(id)
                .orElseThrow(()-> new NotFoundException(Puja.class.getSimpleName(), id.toString()));

        pujaToUpdate.setMontOffer(pujaUpdateParams.getMontOffer());
        pujaToUpdate.setOfferDate(LocalDateTime.now());

        return pujaJpaRepository.save(pujaToUpdate);
    }

    public List<Puja> findAllPujas (int offset, int limit){
        Page<Puja> page = pujaJpaRepository.findAll(PageRequest.of(offset, limit));
        return page.getContent();
    }

    //TODO  El Objetivo Obtener la Puja con mayor monto

    public Puja getPujaBiggerMont (List<Puja> pujas){
        return pujas.stream()
                .max(Comparator.comparing(Puja::getMontOffer))
                .orElse(null);
    }



}
