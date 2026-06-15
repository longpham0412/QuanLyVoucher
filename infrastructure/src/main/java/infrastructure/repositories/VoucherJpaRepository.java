package infrastructure.repositories;

import infrastructure.entities.VoucherJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VoucherJpaRepository extends JpaRepository<VoucherJpaEntity, Long> {
    Optional<VoucherJpaEntity> findByCodeIgnoreCase(String code);

    List<VoucherJpaEntity> findByCodeContainingIgnoreCase(String code);

    boolean existsByCodeIgnoreCase(String code);

    boolean existsByCodeIgnoreCaseAndIdNot(String code, Long id);
}
