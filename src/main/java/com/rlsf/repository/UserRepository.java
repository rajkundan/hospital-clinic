package com.rlsf.repository;


import com.rlsf.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNumber(String phoneNumber);

    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
    Boolean existsByPhoneNumber(String phoneNumber);

    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.name = 'ROLE_DOCTOR' AND u.active = true")
    List<User> findAllActiveDoctors();

    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.name = 'ROLE_RECEPTION' AND u.active = true")
    List<User> findAllActiveReceptionists();

    List<User> findByActiveTrue();
}
