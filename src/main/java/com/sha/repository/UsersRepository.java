package com.sha.repository;

import com.sha.entity.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {
    Page<Users> findAll(Pageable pageable);

    // Optional: if you want search + pagination
    Page<Users> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
