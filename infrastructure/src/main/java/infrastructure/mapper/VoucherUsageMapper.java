package infrastructure.mapper;

import domain.entities.VoucherUsage;
import infrastructure.entities.VoucherUsageJpaEntity;

public final class VoucherUsageMapper {
    private VoucherUsageMapper() {
    }

    public static VoucherUsage toDomain(VoucherUsageJpaEntity entity) {
        if (entity == null) {
            return null;
        }
        VoucherUsage usage = new VoucherUsage();
        usage.setId(entity.getId());
        usage.setUserId(entity.getUserId());
        usage.setVoucherId(entity.getVoucherId());
        usage.setUsedAt(entity.getUsedAt());
        return usage;
    }

    public static VoucherUsageJpaEntity toEntity(VoucherUsage domain) {
        if (domain == null) {
            return null;
        }
        VoucherUsageJpaEntity entity = new VoucherUsageJpaEntity();
        entity.setId(domain.getId());
        entity.setUserId(domain.getUserId());
        entity.setVoucherId(domain.getVoucherId());
        entity.setUsedAt(domain.getUsedAt());
        return entity;
    }
}
