package com.example.subastabackend.repository;

import com.example.subastabackend.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductJpaRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByNameProduct(String nameProduct);//es un metodo mágico

    //TODO Métodos magicos- implementarlos con los metodos magicos(findByNameProductAndPriceProduct)
    @Query("SELECT prod FROM product prod WHERE lower(prod.nameProduct) LIKE CONCAT('%',lower(:keyword), '%') OR lower(prod.priceProduct) LIKE CONCAT('%' ,lower(:keyword), '%') OR lower(prod.brandProduct) LIKE CONCAT('%',lower(:keyword), '%') OR lower(prod.description) LIKE CONCAT('%' ,lower(:keyword), '%')")
    List<Product> search (@Param(value = "keyword") String keyword);
}
