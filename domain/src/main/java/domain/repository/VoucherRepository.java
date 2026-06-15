package domain.repository;

import domain.entities.Voucher;

import java.util.List;
import java.util.Optional;

public interface VoucherRepository {
    Voucher save(Voucher voucher);

    Optional<Voucher> findById(Long id);

    List<Voucher> findAll();

    List<Voucher> findByCodeContainingIgnoreCase(String code);

    Optional<Voucher> findByCodeIgnoreCase(String code);

    boolean existsByCodeIgnoreCase(String code);

    boolean existsByCodeIgnoreCaseAndIdNot(String code, Long id);

    void deleteById(Long id);
}
