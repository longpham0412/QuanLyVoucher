package infrastructure.repositories;

import infrastructure.entities.VoucherUsageJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoucherUsageJpaRepository extends JpaRepository<VoucherUsageJpaEntity, Long> {
}
