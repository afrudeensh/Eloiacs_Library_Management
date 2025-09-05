package com.sha.serviceImpl;

import com.sha.DTO.UsersDTO;
import com.sha.entity.Users;
import com.sha.exception.ResourceNotFoundException;
import com.sha.repository.UsersRepository;
import com.sha.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    private UsersRepository usersRepository;

    public List<Users> getAllUsers() {
        return usersRepository.findAll();
    }

    public Users getById(Long id) {
        return usersRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with Id " + id));
    }

    @Override
    public Users create(UsersDTO usersDTO) {
        Users users = new Users();
        users.setName(usersDTO.getName());
        users.setAddress(usersDTO.getAddress());
        users.setCreatedAt(usersDTO.getCreatedAt());
        users.setEmail(usersDTO.getEmail());
        users.setGender(usersDTO.getGender());
        users.setDob(usersDTO.getDob());
        return usersRepository.save(users);
    }

    @Override
    public Users update(UsersDTO usersDTO, Long id) {
        Users users = usersRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Id not Found For Updating"));
        users.setAddress(usersDTO.getAddress());
        users.setCreatedAt(usersDTO.getCreatedAt());
        users.setEmail(usersDTO.getEmail());
        users.setGender(usersDTO.getGender());
        users.setDob(usersDTO.getDob());
        Users updated = usersRepository.save(users);
        return updated;
    }

    @Override
    public void delete(Long id) {
        Users user = usersRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));

        usersRepository.deleteById(id);
    }

    @Override
    public Page<Users> getAllUsers(Pageable pageable) {
        return usersRepository.findAll(pageable);
    }
}
