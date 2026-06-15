package application.dto.usecase;

import application.dto.response.PageResponse;
import application.dto.response.VoucherResponse;
import domain.entities.Voucher;
import domain.repository.VoucherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ListVoucherUseCase {
    private final VoucherRepository voucherRepository;

    public ListVoucherUseCase(VoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @Transactional(readOnly = true)
    public List<VoucherResponse> findAll() {
        return toResponses(voucherRepository.findAll());
    }

    @Transactional(readOnly = true)
    public PageResponse<VoucherResponse> findAll(int page, int size) {
        List<VoucherResponse> all = findAll();
        int safePage = Math.max(page, 1);
        int safeSize = Math.max(size, 1);
        int fromIndex = Math.min((safePage - 1) * safeSize, all.size());
        int toIndex = Math.min(fromIndex + safeSize, all.size());
        List<VoucherResponse> items = all.subList(fromIndex, toIndex);
        int totalPages = all.isEmpty() ? 0 : (int) Math.ceil((double) all.size() / safeSize);
        return new PageResponse<VoucherResponse>(items, safePage, safeSize, all.size(), totalPages);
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
