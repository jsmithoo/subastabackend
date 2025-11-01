package com.example.subastabackend.service;

import com.example.subastabackend.domain.Puja;
import com.example.subastabackend.domain.Subasta;
import com.example.subastabackend.domain.User;
import com.example.subastabackend.exception.ConflictException;
import com.example.subastabackend.exception.NotFoundException;
import com.example.subastabackend.repository.SubastaJpaRepository;
import com.example.subastabackend.service.params.PujaCreationParams;
import com.example.subastabackend.service.params.SubastaUpdateParams;
import lombok.AllArgsConstructor;
import org.hibernate.Hibernate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class SubastaService {

    private final SubastaJpaRepository subastaJpaRepository;
    private final UserService userService;

    public Subasta findById(Long id) {
        return subastaJpaRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(Subasta.class.getSimpleName(), id.toString()));
    }

    public Subasta save(Subasta subasta) {
        return subastaJpaRepository.save(subasta);
    }

    public void deleteById(Long id) {
        subastaJpaRepository.findById(id).ifPresentOrElse((subasta) -> subastaJpaRepository.deleteById(id),
                () -> {
                    throw new NotFoundException(Subasta.class.getSimpleName(), id.toString());
                });
    }

    public Subasta updateSubasta(Long id, SubastaUpdateParams subastaUpdateParams) {
        Subasta subastaUpdate = subastaJpaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(Subasta.class.getSimpleName(), id.toString()));

        subastaUpdate.setStartDate(subastaUpdateParams.getStartDate());
        subastaUpdate.setEndDate(subastaUpdateParams.getEndDate());
        return subastaJpaRepository.save(subastaUpdate);
    }

    @Transactional
    public List<Puja> getPujasBySubasta(Long id) {
        Optional<Subasta> subastaId = subastaJpaRepository.findById(id);
        if (subastaId.isPresent()) {
            Subasta subasta = subastaId.get();
            Hibernate.initialize(subasta.getPujaList());
            return subasta.getPujaList();
        } else {
            throw new NotFoundException(Subasta.class.getSimpleName(), id.toString());
        }
    }

    @Transactional(readOnly = true)
    public List<User> getListUserForSubasta(Long id) {
        Optional<Subasta> subasta = subastaJpaRepository.findById(id);
        if (subasta.isPresent()) {
            Subasta subastaGet = subasta.get();
            Hibernate.initialize(subastaGet.getListUser());
            return subastaGet.getListUser();
        } else {
            throw new NotFoundException(Subasta.class.getSimpleName(), id.toString());
        }
    }

    public List<Subasta> findAllSubastas(int offset, int limit) {
        Page<Subasta> page = subastaJpaRepository.findAll(PageRequest.of(offset, limit));
        return page.getContent();
    }

    @Transactional(readOnly = true)
    public Puja getLastPuja(Long id) {
        Optional<Subasta> subasta = subastaJpaRepository.findById(id);
        if (subasta.isPresent()) {
            Subasta subastaGet = subasta.get();
            Hibernate.initialize(subastaGet.getPujaList());
            return subastaGet.getPujaList().stream().max(Comparator.comparing(Puja::getMontOffer)).get();
        } else {
            throw new NotFoundException(Subasta.class.getSimpleName(), id.toString());
        }
    }

    @Transactional
    public Puja addPuja (PujaCreationParams pujaCreationParams, Long id){
        Optional<Subasta> subasta = subastaJpaRepository.findById(id);
        if (subasta.isPresent()) {
            Subasta subastaGet = subasta.get();
            Hibernate.initialize(subastaGet.getPujaList());
            float currentBiggerMontOffer = getLastPuja(id).getMontOffer();
            if(pujaCreationParams.getMontOffer() < currentBiggerMontOffer ){
                throw new ConflictException("The offer mont must be bigger than the offer mont of last puja");
            }

            Puja puja = new Puja();
            puja.setMontOffer(pujaCreationParams.getMontOffer());
            puja.setOfferDate(LocalDateTime.now());

            User user = userService.findByUserName(pujaCreationParams.getUsername())
                    .orElseThrow(() -> new NotFoundException(User.class.getSimpleName(), pujaCreationParams.getUsername()));

            puja.setUser(user);
            puja.setSubasta(subastaGet);
            subastaGet.getPujaList().add(puja);
            subastaJpaRepository.save(subastaGet);
            return puja;
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, Subasta.class.getSimpleName() + " not found with id: " + id);
        }
    }
}
