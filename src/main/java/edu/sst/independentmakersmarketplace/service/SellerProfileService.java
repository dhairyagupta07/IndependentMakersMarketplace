package edu.sst.independentmakersmarketplace.service;

import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import edu.sst.independentmakersmarketplace.repository.SellerProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import edu.sst.independentmakersmarketplace.exception.ResourceNotFoundException;
import edu.sst.independentmakersmarketplace.exception.DuplicateResourceException;

import java.util.HashSet;
import java.util.List;

@Service
@Transactional
public class SellerProfileService {

    private final SellerProfileRepository sellerProfileRepository;

    public SellerProfileService(SellerProfileRepository sellerProfileRepository) {
        this.sellerProfileRepository = sellerProfileRepository;
    }

    public SellerProfileResponse create(SellerProfileCreateRequest request) {
        if (sellerProfileRepository.findByEmailIgnoreCase(request.contactEmail()).isPresent()) {
            throw new DuplicateResourceException("Contact email already exists");
        }

        SellerProfile seller = new SellerProfile();
        seller.setShopName(request.shopName());
        seller.setContactEmail(request.contactEmail());
        seller.setShopDescription(request.shopDescription());
        seller.setTags(request.tags() == null ? new HashSet<>() : new HashSet<>(request.tags()));

        return toResponse(sellerProfileRepository.save(seller));
    }

    @Transactional(readOnly = true)
    public List<SellerProfileResponse> findAll() {
        return sellerProfileRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SellerProfileResponse findById(Long id) {
        return toResponse(getSellerOrThrow(id));
    }

    public SellerProfileResponse replace(Long id, SellerProfileReplaceRequest request) {
        SellerProfile seller = getSellerOrThrow(id);

        sellerProfileRepository.findByEmailIgnoreCase(request.contactEmail())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException("Contact email already exists");
                });

        seller.setShopName(request.shopName());
        seller.setContactEmail(request.contactEmail());
        seller.setShopDescription(request.shopDescription());
        seller.setTags(request.tags() == null ? new HashSet<>() : new HashSet<>(request.tags()));

        return toResponse(sellerProfileRepository.save(seller));
    }

    public SellerProfileResponse patch(Long id, SellerProfilePatchRequest request) {
        SellerProfile seller = getSellerOrThrow(id);

        if (request.shopName() != null) {
            seller.setShopName(request.shopName());
        }

        if (request.contactEmail() != null) {
            sellerProfileRepository.findByEmailIgnoreCase(request.contactEmail())
                    .filter(existing -> !existing.getId().equals(id))
                    .ifPresent(existing -> {
                        throw new DuplicateResourceException("Contact email already exists");
                    });
            seller.setContactEmail(request.contactEmail());
        }

        if (request.shopDescription() != null) {
            seller.setShopDescription(request.shopDescription());
        }

        if (request.tags() != null) {
            seller.setTags(new HashSet<>(request.tags()));
        }

        return toResponse(sellerProfileRepository.save(seller));
    }

    @Transactional(readOnly = true)
    public List<SellerProfileResponse> searchByTag(String tag) {
        return sellerProfileRepository.findDistinctByTag(tag)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private SellerProfile getSellerOrThrow(Long id) {
        return sellerProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seller profile not found"));
    }

    private SellerProfileResponse toResponse(SellerProfile seller) {
        return new SellerProfileResponse(
                seller.getId(),
                seller.getShopName(),
                seller.getContactEmail(),
                seller.getShopDescription(),
                new HashSet<>(seller.getTags())
        );
    }
}
