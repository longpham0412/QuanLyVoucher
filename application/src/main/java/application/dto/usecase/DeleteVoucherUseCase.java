package application.dto.usecase;

import application.dto.request.DeleteVoucherRequest;
import domain.exception.BusinessException;
import domain.repository.VoucherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeleteVoucherUseCase {
    private final VoucherRepository voucherRepository;

    public DeleteVoucherUseCase(VoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @Transactional
    public void delete(DeleteVoucherRequest request) {
        if (!voucherRepository.findById(request.getId()).isPresent()) {
            throw new BusinessException("Voucher not found");
        }
        voucherRepository.deleteById(request.getId());
    }
}
