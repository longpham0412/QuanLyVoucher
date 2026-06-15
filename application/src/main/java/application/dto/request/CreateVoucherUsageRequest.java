package application.dto.request;

import javax.validation.constraints.NotNull;

public class CreateVoucherUsageRequest {
    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message = "voucherId is required")
    private Long voucherId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getVoucherId() {
        return voucherId;
    }

    public void setVoucherId(Long voucherId) {
        this.voucherId = voucherId;
    }
}
