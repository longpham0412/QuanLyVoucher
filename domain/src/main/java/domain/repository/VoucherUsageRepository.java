package domain.repository;

import domain.entities.VoucherUsage;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;

public interface VoucherUsageRepository {
    VoucherUsage save(VoucherUsage voucherUsage);

    List<VoucherUsage> findAll();
    Page<VoucherUsage> findAll(Pageable pageable);
}
