package infrastructure.mapper;

import domain.entities.Voucher;
import infrastructure.entities.VoucherJpaEntity;

public final class VoucherMapper {
    private VoucherMapper() {
    }

    public static Voucher toDomain(VoucherJpaEntity entity) {
        if (entity == null) {
            return null;
        }
        Voucher voucher = new Voucher();
        voucher.setId(entity.getId());
        voucher.setCode(entity.getCode());
        voucher.setDiscountPercent(entity.getDiscountPercent());
        voucher.setQuantity(entity.getQuantity());
        voucher.setExpiredDate(entity.getExpiredDate());
        voucher.setStatus(entity.getStatus());
        voucher.setCreatedAt(entity.getCreatedAt());
        return voucher;
    }

    public static VoucherJpaEntity toEntity(Voucher domain) {
        if (domain == null) {
            return null;
        }
        VoucherJpaEntity entity = new VoucherJpaEntity();
        entity.setId(domain.getId());
        entity.setCode(domain.getCode());
        entity.setDiscountPercent(domain.getDiscountPercent());
        entity.setQuantity(domain.getQuantity());
        entity.setExpiredDate(domain.getExpiredDate());
        entity.setStatus(domain.getStatus());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}
