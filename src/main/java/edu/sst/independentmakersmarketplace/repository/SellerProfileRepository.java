
package edu.sst.independentmakersmarketplace.repository;

import edu.sst.independentmakersmarketplace.entity.SellerProfile;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SellerProfileRepository
        extends JpaRepository<SellerProfile, Long> {

    @Query("""
        SELECT s FROM SellerProfile s
        WHERE LOWER(s.contactEmail) = LOWER(:email)
        """)
    Optional<SellerProfile> findByEmailIgnoreCase(
            @Param("email") String email
    );

    @Query(
            value = """
            SELECT DISTINCT s FROM SellerProfile s
            JOIN s.tags tag
            WHERE LOWER(tag) = LOWER(:tag)
            ORDER BY s.id ASC
            """,
            countQuery = """
            SELECT COUNT(DISTINCT s.id) FROM SellerProfile s
            JOIN s.tags tag
            WHERE LOWER(tag) = LOWER(:tag)
            """
    )
    Page<SellerProfile> findDistinctByTag(
            @Param("tag") String tag,
            Pageable pageable
    );
}
