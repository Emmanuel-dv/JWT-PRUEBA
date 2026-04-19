package org.iesbelen.jwt.repositories;

import org.iesbelen.jwt.models.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio de datos para la entidad User.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Data JPA creará la consulta SQL automáticamente:
    // "SELECT * FROM users WHERE email = ?"
    Optional<User> findByEmail(String email);

}
