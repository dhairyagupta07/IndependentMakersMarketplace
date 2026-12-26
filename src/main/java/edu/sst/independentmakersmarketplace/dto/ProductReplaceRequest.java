package edu.sst.independentmakersmarketplace.dto;

import edu.sst.independentmakersmarketplace.validation.TrimmedLength;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record ProductReplaceRequest(

        @NotBlank(message = "Product name is required")
        @TrimmedLength(min = 2, max = 100,
                message = "Product name must be 2 to 100 characters after trimming")
        String productName,

        @NotBlank(message = "Product description is required")
        @TrimmedLength(min = 5, max = 1000,
                message = "Product description must be 5 to 1000 characters after trimming")
        String description,

        @NotNull(message = "Tags array is required")
        @Size(max = 10, message = "Maximum 10 tags are allowed")
        Set<
                @NotBlank(message = "Tags cannot be blank")
                @TrimmedLength(min = 1, max = 40,
                        message = "Each tag must be 1 to 40 characters after trimming")
                        String
                > tags,

        @NotNull(message = "Owner ID is required")
        @Positive(message = "Owner ID must be positive")
        Long ownerId
) {}