package edu.sst.independentmakersmarketplace.dto;

import java.util.Set;

public record ProductPatchRequest(

        String productName,

        String description,

        Set<String> tags,

        Long ownerId
) {
}
