package application.dto.usecase;

import application.dto.request.CreateVoucherUsageRequest;
import application.dto.response.VoucherUsageResponse;
import domain.entities.User;
import domain.entities.Voucher;
import domain.entities.VoucherStatus;
import domain.entities.VoucherUsage;
import domain.exception.BusinessException;
import domain.repository.UserRepository;
import domain.repository.VoucherRepository;
import domain.repository.VoucherUsageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class CreateVoucherUsageUseCase {
    private final VoucherUsageRepository voucherUsageRepository;
    private final UserRepository userRepository;
    private final VoucherRepository voucherRepository;

    public CreateVoucherUsageUseCase(VoucherUsageRepository voucherUsageRepository,
                                     UserRepository userRepository,
                                     VoucherRepository voucherRepository) {
        this.voucherUsageRepository = voucherUsageRepository;
        this.userRepository = userRepository;
        this.voucherRepository = voucherRepository;
    }

    @Transactional
    public VoucherUsageResponse create(CreateVoucherUsageRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new java.util.NoSuchElementException("User not found"));
        Voucher voucher = voucherRepository.findById(request.getVoucherId())
                .orElseThrow(() -> new java.util.NoSuchElementException("Voucher not found"));

        validateVoucher(voucher);
        voucher.setQuantity(voucher.getQuantity() - 1);
        voucherRepository.save(voucher);

        VoucherUsage usage = new VoucherUsage();
        usage.setUserId(user.getId());
        usage.setVoucherId(voucher.getId());
        VoucherUsage saved = voucherUsageRepository.save(usage);

        VoucherUsageResponse response = new VoucherUsageResponse();
        response.setId(saved.getId());
        response.setUserId(saved.getUserId());
        response.setVoucherId(saved.getVoucherId());
        response.setUsedAt(saved.getUsedAt());
        return response;
    }

    private void validateVoucher(Voucher voucher) {
        if (voucher.getStatus() != VoucherStatus.ACTIVE) {
            throw new BusinessException("Voucher inactive");
        }
        if (voucher.getExpiredDate() != null && voucher.getExpiredDate().isBefore(LocalDate.now())) {
            throw new BusinessException("Voucher expired");
        }
        if (voucher.getQuantity() == null || voucher.getQuantity() <= 0) {
            throw new BusinessException("Voucher quantity is zero");
        }
    }
}
