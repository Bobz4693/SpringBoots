package co.istad.hom.webmvc.repository;

import co.istad.hom.webmvc.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderLineRepository extends JpaRepository<Category, Integer> {
}
