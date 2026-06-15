package application.dto.usecase;

import application.dto.request.CreateVoucherRequest;
import application.dto.response.VoucherResponse;
import domain.entities.Voucher;
import domain.entities.VoucherStatus;
import domain.exception.BusinessException;
import domain.repository.VoucherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class CreateVoucherUseCase {
    private final VoucherRepository voucherRepository;

    public CreateVoucherUseCase(VoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @Transactional
    public VoucherResponse create(CreateVoucherRequest request) {
        String code = normalizeCode(request.getCode());
        if (voucherRepository.existsByCodeIgnoreCase(code)) {
            throw new BusinessException("Voucher code already exists");
        }

        Voucher voucher = new Voucher();
        voucher.setCode(code);
        voucher.setDiscountPercent(request.getDiscountPercent());
        voucher.setQuantity(request.getQuantity());
        voucher.setExpiredDate(request.getExpiredDate());
        voucher.setStatus(parseStatus(request.getStatus()));

        Voucher saved = voucherRepository.save(voucher);
        return toResponse(saved);
    }

    private VoucherResponse toResponse(Voucher voucher) {
        VoucherResponse response = new VoucherResponse();
        response.setId(voucher.getId());
        response.setCode(voucher.getCode());
        response.setDiscountPercent(voucher.getDiscountPercent());
        response.setQuantity(voucher.getQuantity());
        response.setExpiredDate(voucher.getExpiredDate());
        response.setStatus(voucher.getStatus() == null ? null : voucher.getStatus().name());
        response.setCreatedAt(voucher.getCreatedAt());
        return response;
    }

    private VoucherStatus parseStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            return VoucherStatus.ACTIVE;
        }
        try {
            return VoucherStatus.valueOf(status.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new BusinessException("Invalid voucher status");
        }
    }

    private String normalizeCode(String code) {
        return code == null ? null : code.trim().toUpperCase(Locale.ROOT);
    }
}
