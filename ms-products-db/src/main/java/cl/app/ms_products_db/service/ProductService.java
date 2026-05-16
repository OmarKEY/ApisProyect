package cl.app.ms_products_db.service;

import cl.app.ms_products_db.model.dto.ProductDTO;
import cl.app.ms_products_db.model.entities.Product;
import cl.app.ms_products_db.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    public List<ProductDTO> findAll(){
        List<ProductDTO> dtoList = new ArrayList<>();

        for(Product product: productRepository.findAll()) {
            dtoList.add(entityToDTO(product));
        }

        return dtoList;
    }

    public ProductDTO entityToDTO(Product product){
        return new ProductDTO(product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice());

    }

}
