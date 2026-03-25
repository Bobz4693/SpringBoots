package co.istad.hom.webmvc.repository;

import co.istad.hom.webmvc.domain.Category;
import co.istad.hom.webmvc.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
