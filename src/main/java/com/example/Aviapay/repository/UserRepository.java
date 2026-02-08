package com.example.Aviapay.repository;

import com.example.Aviapay.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByFirstNameAndLastNameAndAge(
            String firstName,
            String lastName,
            int age
    );
}
