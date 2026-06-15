package infrastructure.adapters;

import domain.entities.VoucherUsage;
import domain.repository.VoucherUsageRepository;
import infrastructure.entities.VoucherUsageJpaEntity;
import infrastructure.mapper.VoucherUsageMapper;
import infrastructure.repositories.VoucherUsageJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class VoucherUsageRepositoryAdapter implements VoucherUsageRepository {
    private final VoucherUsageJpaRepository voucherUsageJpaRepository;

    public VoucherUsageRepositoryAdapter(VoucherUsageJpaRepository voucherUsageJpaRepository) {
        this.voucherUsageJpaRepository = voucherUsageJpaRepository;
    }

    @Override
    public VoucherUsage save(VoucherUsage voucherUsage) {
        VoucherUsageJpaEntity saved = voucherUsageJpaRepository.save(VoucherUsageMapper.toEntity(voucherUsage));
        return VoucherUsageMapper.toDomain(saved);
    }

    @Override
    public List<VoucherUsage> findAll() {
        List<VoucherUsage> result = new ArrayList<VoucherUsage>();
        for (VoucherUsageJpaEntity entity : voucherUsageJpaRepository.findAll()) {
            result.add(VoucherUsageMapper.toDomain(entity));
        }
        return result;
    }
    @Override
    public Page<VoucherUsage> findAll(Pageable pageable){
        return voucherUsageJpaRepository.findAll(pageable).map(VoucherUsageMapper::toDomain);
    }
}
