package org.cic.ordermanagement.model.repository;

import org.cic.ordermanagement.model.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends PagingAndSortingRepository<Product, Integer> {

    /**
     * Get all available products with optional filters and pagination
     * - Only products with stock_quantity > 0 and is_active = 1
     * - Optional filters: brandId, categoryId, searchTerm (all nullable)
     * - Sorting and pagination handled by Pageable
     */
    @Query("""
        SELECT p FROM Product p
        WHERE p.stockQuantity > 0
        AND p.isActive = true
        AND (:brandId IS NULL OR p.brandId = :brandId)
        AND (:categoryId IS NULL OR p.categoryId = :categoryId)
        AND (:searchTerm IS NULL OR 
             LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR 
             LOWER(p.shortDescription) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR
             LOWER(p.longDescription) LIKE LOWER(CONCAT('%', :searchTerm, '%')))
    """)
    Page<Product> findAvailableProducts(
            @Param("brandId") Integer brandId,
            @Param("categoryId") Integer categoryId,
            @Param("searchTerm") String searchTerm,
            Pageable pageable
    );
}