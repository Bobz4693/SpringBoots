package co.istad.hom.webmvc.repository;

import co.istad.hom.webmvc.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,String> {
}
