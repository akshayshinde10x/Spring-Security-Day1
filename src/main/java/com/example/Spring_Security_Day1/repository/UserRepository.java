package com.example.Spring_Security_Day1.repository;

import com.example.Spring_Security_Day1.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

    Optional<Users> findByEmail(String email);
    // select * from users where email = ?1

    boolean existsByEmail(String email);
    // select count(*) > 0 from users where email = ?1
}
