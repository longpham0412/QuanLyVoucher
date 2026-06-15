package presentation.controller;

import application.dto.request.CreateVoucherUsageRequest;
import application.dto.response.ApiResponse;
import application.dto.response.VoucherUsageResponse;
import application.dto.usecase.CreateVoucherUsageUseCase;
import application.dto.usecase.ListVoucherUsageUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/voucher-usages")
@Validated
public class VoucherUsageController {
    private final CreateVoucherUsageUseCase createVoucherUsageUseCase;
    private final ListVoucherUsageUseCase listVoucherUsageUseCase;

    public VoucherUsageController(CreateVoucherUsageUseCase createVoucherUsageUseCase,
                                  ListVoucherUsageUseCase listVoucherUsageUseCase) {
        this.createVoucherUsageUseCase = createVoucherUsageUseCase;
        this.listVoucherUsageUseCase = listVoucherUsageUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<VoucherUsageResponse>> create(@Valid @RequestBody CreateVoucherUsageRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Use voucher successfully", createVoucherUsageUseCase.create(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<VoucherUsageResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success("Get voucher usages successfully", listVoucherUsageUseCase.findAll()));
    }
}
