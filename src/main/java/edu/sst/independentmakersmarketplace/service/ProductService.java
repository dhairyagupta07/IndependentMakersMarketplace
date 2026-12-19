package edu.sst.independentmakersmarketplace.service;

import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.entity.Product;
import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import edu.sst.independentmakersmarketplace.repository.ProductRepository;
import edu.sst.independentmakersmarketplace.repository.SellerProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import edu.sst.independentmakersmarketplace.exception.ResourceNotFoundException;

import java.util.HashSet;
import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final SellerProfileRepository sellerProfileRepository;

    public ProductService(
            ProductRepository productRepository,
            SellerProfileRepository sellerProfileRepository
    ) {
        this.productRepository = productRepository;
        this.sellerProfileRepository = sellerProfileRepository;
    }

    public ProductResponse create(ProductCreateRequest request) {
        SellerProfile owner = getOwnerOrThrow(request.ownerId());

        Product product = new Product();
        product.setProductName(request.productName());
        product.setDescription(request.description());
        product.setTags(request.tags() == null ? new HashSet<>() : new HashSet<>(request.tags()));
        product.setOwner(owner);

        return toResponse(productRepository.save(product));
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return toResponse(getProductOrThrow(id));
    }

    public ProductResponse replace(Long id, ProductReplaceRequest request) {
        Product product = getProductOrThrow(id);
        SellerProfile owner = getOwnerOrThrow(request.ownerId());

        product.setProductName(request.productName());
        product.setDescription(request.description());
        product.setTags(request.tags() == null ? new HashSet<>() : new HashSet<>(request.tags()));
        product.setOwner(owner);

        return toResponse(productRepository.save(product));
    }

    public ProductResponse patch(Long id, ProductPatchRequest request) {
        Product product = getProductOrThrow(id);

        if (request.productName() != null) {
            product.setProductName(request.productName());
        }

        if (request.description() != null) {
            product.setDescription(request.description());
        }

        if (request.tags() != null) {
            product.setTags(new HashSet<>(request.tags()));
        }

        if (request.ownerId() != null) {
            product.setOwner(getOwnerOrThrow(request.ownerId()));
        }

        return toResponse(productRepository.save(product));
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> searchByTag(String tag) {
        return productRepository.findDistinctByTag(tag)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findByOwnerId(Long ownerId) {
        getOwnerOrThrow(ownerId);

        return productRepository.findByOwner_Id(ownerId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private SellerProfile getOwnerOrThrow(Long ownerId) {
        return sellerProfileRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Seller profile not found"));
    }

    private Product getProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getProductName(),
                product.getDescription(),
                new HashSet<>(product.getTags()),
                product.getOwner().getId()
        );
    }
}
