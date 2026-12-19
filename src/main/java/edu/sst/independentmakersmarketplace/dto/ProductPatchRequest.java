package edu.sst.independentmakersmarketplace.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import java.util.Set;

public record ProductPatchRequest(

        @Pattern(regexp = ".*\\S.*", message = "Product name cannot be blank")
        String productName,

        String description,

        Set<String> tags,

        @Positive(message = "Owner ID must be positive")
        Long ownerId
) {}
