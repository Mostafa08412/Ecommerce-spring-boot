package com.fawrynsquare.ecommerce.Product;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service

public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public Page<Product> getProductsPaginated(int pageNo , int pageSize, boolean isAsc, String sortBy){

        Pageable pageable = PageRequest.of(
                pageNo,
                pageSize,
                isAsc? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending()   );

       return productRepository.findAll(pageable);
    }

    public Product getProductById(UUID id){

        return  productRepository
                .findById(id)
                .orElseThrow(()-> new ProductException.NotFound("Product with Id "+id+ " not found!"));
    }

    public Product getProductBySku(String sku){
        return  productRepository
                .findBySku(sku)
                .orElseThrow(()-> new ProductException.NotFound("Product with Sku "+sku+ " not found!"));
    }

    @Transactional
    public void deduceStock(UUID id , int quantity){

        Product product = getProductById(id);

        if(quantity > product.getAvailableStock())
            throw new ProductException.InsufficientStock("Insufficient stock for product with id "+id);

        product.setAvailableStock(product.getAvailableStock() - quantity);

        productRepository.save(product);
    }
    @Transactional
    public  Product createProduct(String name, BigDecimal originalPrice, String desc, String imageURL, int initialStock, String sku){

        if(productRepository.existsBySku(sku))
            throw new ProductException.Exists("Product with sku "+sku+ " already exists.");

        Product newProduct = Product.builder()
                .name(name)
                .sku(sku)
                .availableStock(initialStock)
                .description(desc)
                .imageURL(imageURL)
                .originalPrice(originalPrice)
                .build();

        productRepository.save(newProduct);

      return newProduct;

    }

    @Transactional
    public void deleteProductById(UUID id){

        if(!productRepository.existsById(id)){
            throw  new ProductException.NotFound("Product with Id "+id+ " not found!");
        }
        productRepository.deleteById(id);
    }
    @Transactional
    public void save(Product product){
        productRepository.save(product);
    }
    @Transactional
    public void saveAll(List<Product> products){
        productRepository.saveAll(products);
    }

}
