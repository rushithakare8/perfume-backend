package com.datatable.practice.serviceImpl;

import com.datatable.practice.dao.ShopRepository;
import com.datatable.practice.dao.UserRepository;
import com.datatable.practice.dto.RegistrationRequestDto;
import com.datatable.practice.entities.Role;
import com.datatable.practice.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ShopRepository shopRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String register(RegistrationRequestDto dto, User currentUser){
        if(userRepository.findByUsername(dto.getUsername()).isPresent()){
            throw new RuntimeException("User already registerd...");
        }
        if(dto.getRole() == Role.MANAGER && currentUser.getRole() != Role.ADMIN){
            throw new RuntimeException("Only Admin Can create manager");
        }

        if(dto.getRole() == Role.CASHIER && (currentUser.getRole() == Role.MANAGER || currentUser.getRole() == Role.ADMIN)){
            throw new RuntimeException("Unable to create staff");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());
        user.setShop(dto.getShop());

        User saved = userRepository.save(user);

        return "User Added succefully";
    }




}