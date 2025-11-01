package com.example.subastabackend.service;

import com.example.subastabackend.domain.User;
import com.example.subastabackend.exception.FileNotFoundException;
import com.example.subastabackend.exception.NotFoundException;
import com.example.subastabackend.repository.UserJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserJpaRepository userJpaRepository;

    public UserService(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    public User findById (Long id){
        return userJpaRepository
                .findById(id)
                .orElseThrow(()-> new NotFoundException(User.class.getSimpleName(), id.toString()));
    }

    public Optional<User> findByUserName (String userName){
        return userJpaRepository.findByUserName(userName);

    }

    public User saveUser (User user){
        if(userJpaRepository.findByUserName(user.getUserName()).isPresent()){
            throw new FileNotFoundException("Usuario ya existe");
        }
        return userJpaRepository.save(user);
    }

    public void deleteByIdUser (Long id){
        userJpaRepository.findById(id).ifPresentOrElse((user) -> userJpaRepository.deleteById(id),
                () -> {
                    throw new NotFoundException(User.class.getSimpleName(), id.toString());
                });
    }


    public List<User> findAllUser (){
        return userJpaRepository.findAll();
    }
}
