package edu.sst.independentmakersmarketplace.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record SellerProfileReplaceRequest(

        @NotBlank(message = "Shop name is required")
        String shopName,

        @NotBlank(message = "Contact email is required")
        @Email(message = "Invalid email format")
        String contactEmail,

        String shopDescription,

        Set<String> tags
) {
}
