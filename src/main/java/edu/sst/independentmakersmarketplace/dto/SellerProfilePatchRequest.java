package edu.sst.independentmakersmarketplace.dto;

import com.fasterxml.jackson.annotation.JsonSetter;
import edu.sst.independentmakersmarketplace.validation.TrimmedLength;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;

import java.util.Set;

public class SellerProfilePatchRequest {

        private String shopName;
        private String contactEmail;
        private String shopDescription;
        private Set<String> tags;

        private boolean shopNameSupplied;
        private boolean contactEmailSupplied;
        private boolean shopDescriptionSupplied;
        private boolean tagsSupplied;

        @JsonSetter("shopName")
        public void setShopName(String shopName) {
                this.shopNameSupplied = true;
                this.shopName = shopName;
        }

        @JsonSetter("contactEmail")
        public void setContactEmail(String contactEmail) {
                this.contactEmailSupplied = true;
                this.contactEmail = contactEmail;
        }

        @JsonSetter("shopDescription")
        public void setShopDescription(String shopDescription) {
                this.shopDescriptionSupplied = true;
                this.shopDescription = shopDescription;
        }

        @JsonSetter("tags")
        public void setTags(Set<String> tags) {
                this.tagsSupplied = true;
                this.tags = tags;
        }

        @AssertTrue(message = "Shop name must be non-null and 2 to 100 characters after trimming")
        public boolean isShopNameValid() {
                return !shopNameSupplied ||
                        (shopName != null &&
                                !shopName.trim().isEmpty() &&
                                shopName.trim().length() >= 2 &&
                                shopName.trim().length() <= 100);
        }

        @AssertTrue(message = "Contact email must be non-null, valid and at most 254 characters")
        public boolean isContactEmailValid() {
                if (!contactEmailSupplied) {
                        return true;
                }

                if (contactEmail == null || contactEmail.length() > 254) {
                        return false;
                }

                return contactEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        }

        @AssertTrue(message = "Shop description must be non-null and 5 to 1000 characters after trimming")
        public boolean isShopDescriptionValid() {
                return !shopDescriptionSupplied ||
                        (shopDescription != null &&
                                !shopDescription.trim().isEmpty() &&
                                shopDescription.trim().length() >= 5 &&
                                shopDescription.trim().length() <= 1000);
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

        public String shopName() {
                return shopName;
        }

        public String contactEmail() {
                return contactEmail;
        }

        public String shopDescription() {
                return shopDescription;
        }

        public Set<String> tags() {
                return tags;
        }
}