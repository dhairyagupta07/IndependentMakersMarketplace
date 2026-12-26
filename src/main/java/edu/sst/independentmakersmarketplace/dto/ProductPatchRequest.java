package edu.sst.independentmakersmarketplace.dto;

import com.fasterxml.jackson.annotation.JsonSetter;
import jakarta.validation.constraints.AssertTrue;

import java.util.Set;

public class ProductPatchRequest {

        private String productName;
        private String description;
        private Set<String> tags;
        private Long ownerId;

        private boolean productNameSupplied;
        private boolean descriptionSupplied;
        private boolean tagsSupplied;
        private boolean ownerIdSupplied;

        @JsonSetter("productName")
        public void setProductName(String productName) {
                this.productNameSupplied = true;
                this.productName = productName;
        }

        @JsonSetter("description")
        public void setDescription(String description) {
                this.descriptionSupplied = true;
                this.description = description;
        }

        @JsonSetter("tags")
        public void setTags(Set<String> tags) {
                this.tagsSupplied = true;
                this.tags = tags;
        }

        @JsonSetter("ownerId")
        public void setOwnerId(Long ownerId) {
                this.ownerIdSupplied = true;
                this.ownerId = ownerId;
        }

        @AssertTrue(message = "Product name must be non-null and 2 to 100 characters after trimming")
        public boolean isProductNameValid() {
                return !productNameSupplied ||
                        (productName != null &&
                                !productName.trim().isEmpty() &&
                                productName.trim().length() >= 2 &&
                                productName.trim().length() <= 100);
        }

        @AssertTrue(message = "Description must be non-null and 5 to 1000 characters after trimming")
        public boolean isDescriptionValid() {
                return !descriptionSupplied ||
                        (description != null &&
                                !description.trim().isEmpty() &&
                                description.trim().length() >= 5 &&
                                description.trim().length() <= 1000);
        }

        @AssertTrue(message = "Tags must contain at most 10 valid entries; use [] to clear tags")
        public boolean isTagsValid() {
                if (!tagsSupplied) {
                        return true;
                }

                if (tags == null || tags.size() > 10) {
                        return false;
                }

                return tags.stream().allMatch(tag ->
                        tag != null &&
                                !tag.trim().isEmpty() &&
                                tag.trim().length() <= 40
                );
        }

        @AssertTrue(message = "Owner ID must be a positive integer when supplied")
        public boolean isOwnerIdValid() {
                return !ownerIdSupplied ||
                        (ownerId != null && ownerId > 0);
        }

        public String productName() {
                return productName;
        }

        public String description() {
                return description;
        }

        public Set<String> tags() {
                return tags;
        }

        public Long ownerId() {
                return ownerId;
        }
}