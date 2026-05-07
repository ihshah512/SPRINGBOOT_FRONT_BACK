package mil.sentinel.sentinel_api.repository;

import mil.sentinel.sentinel_api.domain.Personnel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository  // ← Marks this as a Spring-managed repository bean
// Also enables exception translation (DB exceptions → Spring exceptions)
public interface PersonnelRepository extends JpaRepository<Personnel, Long> {
    // ↑ JpaRepository<EntityType, PrimaryKeyType>
    // Spring generates ALL basic CRUD for you: save(), findById(), findAll(), delete()

    // ← Spring auto-generates SQL from method name:
    // SELECT * FROM personnel WHERE service_number = ?
    Optional<Personnel> findByServiceNumber(String serviceNumber);

    // SELECT * FROM personnel WHERE status = ?
    List<Personnel> findByStatus(Personnel.PersonnelStatus status);

    // SELECT * FROM personnel WHERE branch = ? AND status = ?
    List<Personnel> findByBranchAndStatus(Personnel.Branch branch, Personnel.PersonnelStatus status);

    // SELECT * FROM personnel WHERE last_name ILIKE '%?%'
    List<Personnel> findByLastNameContainingIgnoreCase(String lastName);

    // ← Custom JPQL query (Java query, not SQL — Hibernate translates it)
    @Query("SELECT p FROM Personnel p WHERE p.clearanceLevel = :level AND p.status = 'ACTIVE'")
    List<Personnel> findActiveByClearanceLevel(@Param("level") Personnel.ClearanceLevel level);

    // ← Native SQL query when JPQL isn't enough
    @Query(value = "SELECT COUNT(*) FROM personnel WHERE branch = :branch", nativeQuery = true)
    Long countByBranch(@Param("branch") String branch);

    boolean existsByServiceNumber(String serviceNumber);
}
