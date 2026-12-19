package edu.sst.independentmakersmarketplace.dto;

import java.util.Set;

public record SellerProfilePatchRequest(

        String shopName,

        String contactEmail,

        String shopDescription,

        Set<String> tags
) {
}
