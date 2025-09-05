package com.sha.service;

import com.sha.DTO.UsersDTO;
import com.sha.entity.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UsersService {
    Users create(UsersDTO usersDTO);

    Users update(UsersDTO usersDTO,Long id);

    void delete(Long id);

    Page<Users> getAllUsers(Pageable pageable);
}
