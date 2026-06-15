package presentation.controller;

import application.dto.request.CreateVoucherRequest;
import application.dto.request.DeleteVoucherRequest;
import application.dto.request.UpdateVoucherRequest;
import application.dto.response.ApiResponse;
import application.dto.response.PageResponse;
import application.dto.response.VoucherResponse;
import application.dto.usecase.CreateVoucherUseCase;
import application.dto.usecase.DeleteVoucherUseCase;
import application.dto.usecase.ListVoucherUseCase;
import application.dto.usecase.SearchVoucherUseCase;
import application.dto.usecase.UpdateVoucherUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/vouchers")
@Validated
public class VoucherController {
    private final CreateVoucherUseCase createVoucherUseCase;
    private final UpdateVoucherUseCase updateVoucherUseCase;
    private final ListVoucherUseCase listVoucherUseCase;
    private final SearchVoucherUseCase searchVoucherUseCase;
    private final DeleteVoucherUseCase deleteVoucherUseCase;

    public VoucherController(CreateVoucherUseCase createVoucherUseCase,
                             UpdateVoucherUseCase updateVoucherUseCase,
                             ListVoucherUseCase listVoucherUseCase,
                             SearchVoucherUseCase searchVoucherUseCase,
                             DeleteVoucherUseCase deleteVoucherUseCase) {
        this.createVoucherUseCase = createVoucherUseCase;
        this.updateVoucherUseCase = updateVoucherUseCase;
        this.listVoucherUseCase = listVoucherUseCase;
        this.searchVoucherUseCase = searchVoucherUseCase;
        this.deleteVoucherUseCase = deleteVoucherUseCase;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<VoucherResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success("Get vouchers successfully", listVoucherUseCase.findAll()));
    }

    @GetMapping("/page")
    public ResponseEntity<ApiResponse<PageResponse<VoucherResponse>>> getPage(@RequestParam(value = "page", defaultValue = "1") int page,
                                                                              @RequestParam(value = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success("Get vouchers page successfully", listVoucherUseCase.findAll(page, size)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<VoucherResponse>> create(@Valid @RequestBody CreateVoucherRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Create voucher successfully", createVoucherUseCase.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<VoucherResponse>> update(@PathVariable Long id,
                                                               @Valid @RequestBody UpdateVoucherRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Update voucher successfully", updateVoucherUseCase.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable Long id) {
        deleteVoucherUseCase.delete(new DeleteVoucherRequest(id));
        return ResponseEntity.ok(ApiResponse.success("Delete voucher successfully", null));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<VoucherResponse>>> search(@RequestParam(value = "code", required = false) String code) {
        return ResponseEntity.ok(ApiResponse.success("Search voucher successfully", searchVoucherUseCase.searchByCode(code)));
    }
}
