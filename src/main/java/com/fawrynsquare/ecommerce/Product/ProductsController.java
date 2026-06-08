package com.fawrynsquare.ecommerce.Product;

import com.fawrynsquare.ecommerce.Product.requests.CreateProductRequest;
import com.fawrynsquare.ecommerce.common.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
public class ProductsController {

    private final ProductService productService;

    public ProductsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable UUID id){

        Product product = productService.getProductById(id);

        ApiResponse<Product> response = ApiResponse.success(product,"200","Product found!");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse<List<Product>>> getAllProducts(
            @RequestParam(defaultValue = "0") int pageNo,
            @RequestParam(defaultValue = "1") int pageSize,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "true") boolean isAsc
            )
    {

        Page<Product> product = productService.getProductsPaginated(pageNo,pageSize,isAsc,sortBy);

        ApiResponse<List<Product>> response = ApiResponse.success(product.getContent(),"200","Products found!");

        HashMap<String,String> meta =new HashMap<>();
        meta.put("pageNo","" + product.getNumber());
        meta.put("pageSize","" + product.getSize());
        meta.put("totalPages","" + product.getTotalPages());

        response.setMeta(meta);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<Product>> createProduct(@Valid @RequestBody CreateProductRequest req){

       Product newProduct =  productService.createProduct(req.name(),req.originalPrice(),req.description(),req.imageURL(),req.availableStock(),req.sku());

        ApiResponse<Product> response = ApiResponse.success(newProduct,"201","Product created!");

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}


