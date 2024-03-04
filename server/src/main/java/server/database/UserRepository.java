package server.database;

import commons.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsById(long userId);

    boolean existsByEmail(String email);

    Optional<User> findById(long userId);

    Optional<User> findByEmail(String email);
}
