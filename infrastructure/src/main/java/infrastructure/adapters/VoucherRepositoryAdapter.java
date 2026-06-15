package infrastructure.adapters;

import domain.entities.Voucher;
import domain.repository.VoucherRepository;
import infrastructure.entities.VoucherJpaEntity;
import infrastructure.mapper.VoucherMapper;
import infrastructure.repositories.VoucherJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class VoucherRepositoryAdapter implements VoucherRepository {
    private final VoucherJpaRepository voucherJpaRepository;

    public VoucherRepositoryAdapter(VoucherJpaRepository voucherJpaRepository) {
        this.voucherJpaRepository = voucherJpaRepository;
    }

    @Override
    public Voucher save(Voucher voucher) {
        VoucherJpaEntity saved = voucherJpaRepository.save(VoucherMapper.toEntity(voucher));
        return VoucherMapper.toDomain(saved);
    }

    @Override
    public Optional<Voucher> findById(Long id) {
        Optional<VoucherJpaEntity> entity = voucherJpaRepository.findById(id);
        return entity.isPresent() ? Optional.of(VoucherMapper.toDomain(entity.get())) : Optional.<Voucher>empty();
    }

    @Override
    public List<Voucher> findAll() {
        List<Voucher> result = new ArrayList<Voucher>();
        for (VoucherJpaEntity entity : voucherJpaRepository.findAll()) {
            result.add(VoucherMapper.toDomain(entity));
        }
        return result;
    }

    @Override
    public List<Voucher> findByCodeContainingIgnoreCase(String code) {
        List<Voucher> result = new ArrayList<Voucher>();
        for (VoucherJpaEntity entity : voucherJpaRepository.findByCodeContainingIgnoreCase(code)) {
            result.add(VoucherMapper.toDomain(entity));
        }
        return result;
    }

    @Override
    public Optional<Voucher> findByCodeIgnoreCase(String code) {
        Optional<VoucherJpaEntity> entity = voucherJpaRepository.findByCodeIgnoreCase(code);
        return entity.isPresent() ? Optional.of(VoucherMapper.toDomain(entity.get())) : Optional.<Voucher>empty();
    }

    @Override
    public boolean existsByCodeIgnoreCase(String code) {
        return voucherJpaRepository.existsByCodeIgnoreCase(code);
    }

    @Override
    public boolean existsByCodeIgnoreCaseAndIdNot(String code, Long id) {
        return voucherJpaRepository.existsByCodeIgnoreCaseAndIdNot(code, id);
    }

    @Override
    public void deleteById(Long id) {
        voucherJpaRepository.deleteById(id);
    }
}
