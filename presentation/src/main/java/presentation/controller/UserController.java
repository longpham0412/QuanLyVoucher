package presentation.controller;

import application.dto.request.CreateUserRequest;
import application.dto.response.ApiResponse;
import application.dto.response.UserResponse;
import application.dto.usecase.CreateUserUseCase;
import application.dto.usecase.ListUserUseCase;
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
@RequestMapping("/users")
@Validated
public class UserController {
    private final CreateUserUseCase createUserUseCase;
    private final ListUserUseCase listUserUseCase;

    public UserController(CreateUserUseCase createUserUseCase, ListUserUseCase listUserUseCase) {
        this.createUserUseCase = createUserUseCase;
        this.listUserUseCase = listUserUseCase;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success("Get users successfully", listUserUseCase.findAll()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> create(@Valid @RequestBody CreateUserRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Create user successfully", createUserUseCase.create(request)));
    }
}
