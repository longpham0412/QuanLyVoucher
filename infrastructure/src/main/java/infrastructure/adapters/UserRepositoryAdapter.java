package infrastructure.adapters;

import domain.entities.User;
import domain.repository.UserRepository;
import infrastructure.entities.UserJpaEntity;
import infrastructure.mapper.UserMapper;
import infrastructure.repositories.UserJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryAdapter implements UserRepository {
    private final UserJpaRepository userJpaRepository;

    public UserRepositoryAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public User save(User user) {
        UserJpaEntity saved = userJpaRepository.save(UserMapper.toEntity(user));
        return UserMapper.toDomain(saved);
    }

    @Override
    public List<User> findAll() {
        List<User> result = new ArrayList<User>();
        for (UserJpaEntity entity : userJpaRepository.findAll()) {
            result.add(UserMapper.toDomain(entity));
        }
        return result;
    }

    @Override
    public Optional<User> findById(Long id) {
        Optional<UserJpaEntity> entity = userJpaRepository.findById(id);
        return entity.isPresent() ? Optional.of(UserMapper.toDomain(entity.get())) : Optional.<User>empty();
    }

    @Override
    public Optional<User> findByEmailIgnoreCase(String email) {
        Optional<UserJpaEntity> entity = userJpaRepository.findByEmailIgnoreCase(email);
        return entity.isPresent() ? Optional.of(UserMapper.toDomain(entity.get())) : Optional.<User>empty();
    }

    @Override
    public boolean existsByEmailIgnoreCase(String email) {
        return userJpaRepository.existsByEmailIgnoreCase(email);
    }
}
