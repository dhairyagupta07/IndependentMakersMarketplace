package edu.sst.independentmakersmarketplace.service;

import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.entity.Product;
import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import edu.sst.independentmakersmarketplace.repository.ProductRepository;
import edu.sst.independentmakersmarketplace.repository.SellerProfileRepository;
import edu.sst.independentmakersmarketplace.exception.ProductNotFoundException;
import edu.sst.independentmakersmarketplace.exception.SellerProfileNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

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
    public ProductPageResponse findAll(int page, int size) {
        Pageable pageable = createPageable(page, size);
        Page<Product> productPage = productRepository.findAll(pageable);

        return toPageResponse(productPage, page, size);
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
    public ProductPageResponse searchByTag(String tag, int page, int size) {
        Pageable pageable = createPageable(page, size);
        Page<Product> productPage = productRepository.findDistinctByTag(tag, pageable);

        return toPageResponse(productPage, page, size);
    }

    @Transactional(readOnly = true)
    public ProductPageResponse findByOwnerId(Long ownerId, int page, int size) {
        getOwnerOrThrow(ownerId);

        Pageable pageable = createPageable(page, size);
        Page<Product> productPage = productRepository.findByOwner_Id(ownerId, pageable);

        return toPageResponse(productPage, page, size);
    }

    private Pageable createPageable(int page, int size) {
        return PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.ASC, "id")
        );
    }

    private ProductPageResponse toPageResponse(
            Page<Product> productPage,
            int page,
            int size
    ) {
        return new ProductPageResponse(
                productPage.getContent()
                        .stream()
                        .map(this::toResponse)
                        .toList(),
                page,
                size,
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.getTotalElements() == 0 || productPage.isFirst(),
                productPage.getTotalElements() == 0 || productPage.isLast()
        );
    }

    private SellerProfile getOwnerOrThrow(Long ownerId) {
        return sellerProfileRepository.findById(ownerId)
                .orElseThrow(() ->
                        new SellerProfileNotFoundException(
                                "Seller profile not found with ID: " + ownerId
                        )
                );
    }

    private Product getProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with ID: " + id
                        )
                );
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