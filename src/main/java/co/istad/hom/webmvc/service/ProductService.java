package co.istad.hom.webmvc.service;

import co.istad.hom.webmvc.dto.CreateProductRequest;
import co.istad.hom.webmvc.dto.ProductResponse;
import org.springframework.data.domain.Page;


public interface ProductService {
    Page<ProductResponse> getAll(int pageNumber, int pageSize);

    ProductResponse createNew(CreateProductRequest createProductRequest);

}
