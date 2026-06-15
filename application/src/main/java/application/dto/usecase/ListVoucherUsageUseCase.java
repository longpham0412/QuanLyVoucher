package application.dto.usecase;

import application.dto.response.VoucherUsageResponse;
import domain.entities.VoucherUsage;
import domain.repository.VoucherUsageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ListVoucherUsageUseCase {
    private final VoucherUsageRepository voucherUsageRepository;

    public ListVoucherUsageUseCase(VoucherUsageRepository voucherUsageRepository) {
        this.voucherUsageRepository = voucherUsageRepository;
    }

    @Transactional(readOnly = true)
    public List<VoucherUsageResponse> findAll() {
        List<VoucherUsageResponse> responses = new ArrayList<VoucherUsageResponse>();
        for (VoucherUsage usage : voucherUsageRepository.findAll()) {
            VoucherUsageResponse response = new VoucherUsageResponse();
            response.setId(usage.getId());
            response.setUserId(usage.getUserId());
            response.setVoucherId(usage.getVoucherId());
            response.setUsedAt(usage.getUsedAt());
            responses.add(response);
        }
        return responses;
    }
}
