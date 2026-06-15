package application.dto.request;

import javax.validation.constraints.NotNull;

public class DeleteVoucherRequest {
    @NotNull(message = "id is required")
    private Long id;

    public DeleteVoucherRequest() {
    }

    public DeleteVoucherRequest(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
