package edu.sst.independentmakersmarketplace.dto;

import edu.sst.independentmakersmarketplace.validation.TrimmedLength;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record SellerProfileReplaceRequest(

        @NotBlank(message = "Shop name is required")
        @TrimmedLength(min = 2, max = 100,
                message = "Shop name must be 2 to 100 characters after trimming")
        String shopName,

        @NotBlank(message = "Contact email is required")
        @Email(message = "Invalid email format")
        @Size(max = 254, message = "Email cannot exceed 254 characters")
        String contactEmail,

        @NotBlank(message = "Shop description is required")
        @TrimmedLength(min = 5, max = 1000,
                message = "Shop description must be 5 to 1000 characters after trimming")
        String shopDescription,

        @NotNull(message = "Tags array is required")
        @Size(max = 10, message = "Maximum 10 tags are allowed")
        Set<
                @NotBlank(message = "Tags cannot be blank")
                @TrimmedLength(min = 1, max = 40,
                        message = "Each tag must be 1 to 40 characters after trimming")
                        String
                > tags
) {}