package edu.sst.independentmakersmarketplace.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import java.util.Set;

public record SellerProfilePatchRequest(

        @Pattern(regexp = ".*\\S.*", message = "Shop name cannot be blank")
        String shopName,

        @Email(message = "Invalid email format")
        String contactEmail,

        String shopDescription,

        Set<String> tags
) {}
