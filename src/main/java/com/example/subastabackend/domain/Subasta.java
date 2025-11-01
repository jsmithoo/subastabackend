package com.example.subastabackend.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity(name = "subasta")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Subasta {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Date startDate;
    private Date endDate;

    @OneToOne
    @JoinColumn(name = "product_id", referencedColumnName = "id", nullable = false)
    Product product;

    @OneToMany(mappedBy = "subasta",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Puja> pujaList = new ArrayList<>();

    //TODO Hay q poner una relacion @ManyToOne con usuario

    @JsonIgnore
    @OneToMany(mappedBy = "subasta",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<User> listUser = new ArrayList<>();
}
