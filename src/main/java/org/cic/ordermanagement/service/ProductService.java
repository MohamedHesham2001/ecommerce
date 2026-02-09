package org.cic.ordermanagement.service;

import org.cic.ordermanagement.api.DTO.response.PageResponse;
import org.cic.ordermanagement.api.DTO.response.product.ProductDTO;
import org.cic.ordermanagement.model.entity.Product;
import org.cic.ordermanagement.model.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public PageResponse<ProductDTO> getProducts(
            Integer brandId,
            Integer categoryId,
            String searchTerm,
            int page,
            int size,
            String sortBy) {

        Pageable pageable = createPageable(page, size, sortBy);
        Page<Product> productPage = productRepository.findAvailableProducts(
                brandId,
                categoryId,
                searchTerm,
                pageable
        );

        return mapToPageResponse(productPage);
    }

    /**
     * Create Pageable with conditional featured-first logic
     * - If NO sorting specified → Featured first, then by name
     * - If sorting specified → Pure sorting (no featured-first)
     */
    private Pageable createPageable(int page, int size, String sortBy) {
        Sort sort;

        if ("price_asc".equalsIgnoreCase(sortBy)) {
            // Pure price sorting - low to high (no featured-first)
            sort = Sort.by(Sort.Order.asc("price"));

        } else if ("price_desc".equalsIgnoreCase(sortBy)) {
            // Pure price sorting - high to low (no featured-first)
            sort = Sort.by(Sort.Order.desc("price"));

        } else if ("name".equalsIgnoreCase(sortBy)) {
            // Pure name sorting (no featured-first)
            sort = Sort.by(Sort.Order.asc("name"));

        } else {
            // Default: NO sortBy specified → Featured first, then by name
            sort = Sort.by(
                    Sort.Order.desc("isFeatured"),
                    Sort.Order.asc("name")
            );
        }

        return PageRequest.of(page, size, sort);
    }

    private PageResponse<ProductDTO> mapToPageResponse(Page<Product> productPage) {
        List<ProductDTO> productDTOs = productPage.getContent()
                .stream()
                .map(this::toDTO)
                .toList();

        return new PageResponse<>(
                productDTOs,
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isFirst(),
                productPage.isLast(),
                productPage.isEmpty()
        );
    }

    private ProductDTO toDTO(Product product) {
        // Your mapping logic
        return new ProductDTO();
    }
}
