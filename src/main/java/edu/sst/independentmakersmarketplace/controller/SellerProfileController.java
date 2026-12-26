
package edu.sst.independentmakersmarketplace.controller;

import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.service.SellerProfileService;
import edu.sst.independentmakersmarketplace.validation.TrimmedLength;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping("/api/profiles")
public class SellerProfileController {

    private final SellerProfileService sellerProfileService;

    public SellerProfileController(SellerProfileService sellerProfileService) {
        this.sellerProfileService = sellerProfileService;
    }

    @PostMapping
    public ResponseEntity<SellerProfileResponse> create(
            @Valid @RequestBody SellerProfileCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sellerProfileService.create(request));
    }

    @GetMapping
    public ResponseEntity<SellerProfilePageResponse> findAll(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {

        return ResponseEntity.ok(sellerProfileService.findAll(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SellerProfileResponse> findById(
            @PathVariable @Positive Long id) {

        return ResponseEntity.ok(sellerProfileService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SellerProfileResponse> replace(
            @PathVariable @Positive Long id,
            @Valid @RequestBody SellerProfileReplaceRequest request) {

        return ResponseEntity.ok(sellerProfileService.replace(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SellerProfileResponse> patch(
            @PathVariable @Positive Long id,
            @Valid @RequestBody SellerProfilePatchRequest request) {

        return ResponseEntity.ok(sellerProfileService.patch(id, request));
    }

    @GetMapping("/search")
    public ResponseEntity<SellerProfilePageResponse> searchByTag(
            @RequestParam
            @NotBlank(message = "Tag must not be blank")
            @TrimmedLength(min = 1, max = 40,
                    message = "Tag must be between 1 and 40 characters after trimming")
            String tag,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {

        return ResponseEntity.ok(
                sellerProfileService.searchByTag(tag, page, size)
        );
    }
}
