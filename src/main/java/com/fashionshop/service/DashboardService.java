package com.fashionshop.service;

import com.fashionshop.repository.ProductRepository;
import com.fashionshop.repository.ProductVariantRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    private final ProductRepository productRepo;
    private final ProductVariantRepository variantRepo;

    public DashboardService(ProductRepository productRepo, ProductVariantRepository variantRepo) {
        this.productRepo = productRepo;
        this.variantRepo = variantRepo;
    }

    public long totalProducts() { return productRepo.count(); }
    public long lowStockCount(int threshold) { return variantRepo.countByQuantityInStockLessThan(threshold); }
}
