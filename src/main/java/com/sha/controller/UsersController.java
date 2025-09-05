package com.sha.controller;

import com.sha.DTO.UsersDTO;
import com.sha.entity.Users;
import com.sha.serviceImpl.UsersServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/users")
public class UsersController {

    @Autowired
    private UsersServiceImpl usersService;

    @GetMapping
    public List<Users> getAllUsers() {
        return usersService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Users> getById(@PathVariable Long id) {
        Users users = usersService.getById(id);
        return ResponseEntity.ok(users);
    }

    @PostMapping("/save")
    public Users create(@RequestBody UsersDTO usersDTO) {
        return usersService.create(usersDTO);
    }

    @PutMapping("/{id}")
    public Users update(@RequestBody UsersDTO usersDTO, @PathVariable Long id) {
        return usersService.update(usersDTO, id);
    }

    // Get paginated users
    @GetMapping("/api/v1/users/page")
    public Page<Users> getUsers(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return usersService.getAllUsers(pageable);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usersService.delete(id);
        return ResponseEntity.noContent().build();  // 204 No Content
    }


}
