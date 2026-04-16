package com.amigoscode;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for managing SoftwareEngineer entities.
 *
 * <p>This interface extends Spring Data JPA's {@link JpaRepository} to provide
 * standard CRUD and pagination operations for {@link SoftwareEngineer} instances
 * with the primary key type of {@link Integer}.</p>
 *
 * <p>No additional methods are declared here; Spring Data will provide the
 * implementation at runtime.</p>
 */
public interface SoftwareEngineerRepository
        extends JpaRepository<SoftwareEngineer, Integer> {
}