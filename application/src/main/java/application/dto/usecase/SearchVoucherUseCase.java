package application.dto.usecase;

import application.dto.response.VoucherResponse;
import domain.entities.Voucher;
import domain.repository.VoucherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SearchVoucherUseCase {
    private final VoucherRepository voucherRepository;

    public SearchVoucherUseCase(VoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @Transactional(readOnly = true)
    public List<VoucherResponse> searchByCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            return toResponses(voucherRepository.findAll());
        }
        return toResponses(voucherRepository.findByCodeContainingIgnoreCase(code.trim()));
    }

    private List<VoucherResponse> toResponses(List<Voucher> vouchers) {
        List<VoucherResponse> responses = new ArrayList<VoucherResponse>();
        for (Voucher voucher : vouchers) {
            VoucherResponse response = new VoucherResponse();
            response.setId(voucher.getId());
            response.setCode(voucher.getCode());
            response.setDiscountPercent(voucher.getDiscountPercent());
            response.setQuantity(voucher.getQuantity());
            response.setExpiredDate(voucher.getExpiredDate());
            response.setStatus(voucher.getStatus() == null ? null : voucher.getStatus().name());
            response.setCreatedAt(voucher.getCreatedAt());
            responses.add(response);
        }
        return responses;
    }
}
