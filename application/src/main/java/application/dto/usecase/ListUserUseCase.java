package application.dto.usecase;

import application.dto.response.UserResponse;
import domain.entities.User;
import domain.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ListUserUseCase {
    private final UserRepository userRepository;

    public ListUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        List<UserResponse> responses = new ArrayList<UserResponse>();
        for (User user : userRepository.findAll()) {
            UserResponse response = new UserResponse();
            response.setId(user.getId());
            response.setFullName(user.getFullName());
            response.setEmail(user.getEmail());
            response.setPhone(user.getPhone());
            response.setCreatedAt(user.getCreatedAt());
            responses.add(response);
        }
        return responses;
    }
}
