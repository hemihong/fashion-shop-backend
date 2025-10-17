package com.fashionshop.repository;
import com.fashionshop.model.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {
    long countByQuantityInStockLessThan(int threshold);
}
