package com.example.subastabackend.domain;

import com.example.subastabackend.exception.MandatoryParameterException;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import lombok.*;

import javax.persistence.*;

@Entity(name = "user")
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String userName;
    private String password;

    @ManyToOne
    @JoinColumn(name = "subasta_id")
    private Subasta subasta;

    public User(Long id, String userName, String password,Subasta subasta){
        if(userName == null){
            throw new MandatoryParameterException("userName");
        }
        if(password == null){
            throw new MandatoryParameterException("password");
        }

        this.id = id;
        this.userName = userName;
        this.password = password;
        this.subasta = subasta;
    }
}
