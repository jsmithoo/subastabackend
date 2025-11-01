package com.example.subastabackend.service;

import com.example.subastabackend.domain.Product;
import com.example.subastabackend.exception.NotFoundException;
import com.example.subastabackend.repository.ProductJpaRepository;
import com.example.subastabackend.service.params.ProductUpdateParams;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductJpaRepository productJpaRepository;

    public ProductService(ProductJpaRepository productJpaRepository) {
        this.productJpaRepository = productJpaRepository;
    }
    //TODO Aqui se debe poner el Product y manejar en caso que no exista
    public Product findById (Long id){
        return productJpaRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(Product.class.getSimpleName(), id.toString()));
    }

    //TODO Aqui se debe poner el Product y manejar en caso que no exista
    public Product findByNameProduct(String nameProduct){
        return productJpaRepository
                .findByNameProduct(nameProduct)
                .orElseThrow(() -> new NotFoundException(Product.class.getSimpleName(), nameProduct));
    }

    public Product save (Product product){
        return productJpaRepository.save(product);
    }

    public void deleteById (Long id){
        productJpaRepository.findById(id).ifPresentOrElse((product) -> productJpaRepository.deleteById(id),
                () -> {
                    throw new NotFoundException(Product.class.getSimpleName(), id.toString());
                });
    }

    public Product updateProduct (Long id, ProductUpdateParams productUpdateParams){
        Product productToUpdate = productJpaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(Product.class.getSimpleName(), id.toString()));

            productToUpdate.setNameProduct(productUpdateParams.getNameProduct());
            productToUpdate.setPriceProduct(productUpdateParams.getPriceProduct());
            productToUpdate.setBrandProduct(productUpdateParams.getBrandProduct());
            productToUpdate.setDescription(productUpdateParams.getDescription());
            productToUpdate.setImageProduct(productUpdateParams.getImageProduct());
            return productJpaRepository.save(productToUpdate);

    }

    //TODO Preparar un endpoint que pueda aplicarle un endpoint de filtro
    public List<Product> findAllProducts (String keyword,int offset, int limit){
        if (!Strings.isEmpty(keyword)){
            return productJpaRepository.search(keyword);
        }
        Page<Product> page = productJpaRepository.findAll(PageRequest.of(offset, limit));
        return page.getContent();
    }


}
