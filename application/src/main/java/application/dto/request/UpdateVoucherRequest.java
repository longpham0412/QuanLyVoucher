package application.dto.request;

import javax.validation.constraints.Future;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PositiveOrZero;
import java.time.LocalDate;

public class UpdateVoucherRequest {
    @NotBlank(message = "code is required")
    private String code;

    @NotNull(message = "discountPercent is required")
    @Min(value = 1, message = "discountPercent must be between 1 and 100")
    @Max(value = 100, message = "discountPercent must be between 1 and 100")
    private Integer discountPercent;

    @NotNull(message = "quantity is required")
    @PositiveOrZero(message = "quantity must be greater than or equal to 0")
    private Integer quantity;

    @NotNull(message = "expiredDate is required")
    @Future(message = "expiredDate must be in the future")
    private LocalDate expiredDate;

    private String status;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Integer getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Integer discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDate getExpiredDate() {
        return expiredDate;
    }

    public void setExpiredDate(LocalDate expiredDate) {
        this.expiredDate = expiredDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
