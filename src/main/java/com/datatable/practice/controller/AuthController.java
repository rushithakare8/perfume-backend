package com.datatable.practice.controller;


import com.datatable.practice.dao.UserRepository;
import com.datatable.practice.dto.LoginRequestDto;
import com.datatable.practice.dto.LoginResponseDto;
import com.datatable.practice.dto.RegistrationRequestDto;
import com.datatable.practice.entities.User;
import com.datatable.practice.security.JwtUtil;
import com.datatable.practice.serviceImpl.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authManger;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto dto){
        if(dto.getUsername().isEmpty() || dto.getPassword().isEmpty()){
            throw new RuntimeException("Username and password not empty");
        }
        Authentication auth = authManger.authenticate(new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));
        String token = jwtUtil.generateToken((UserDetails) auth.getPrincipal());
        LoginResponseDto loginResponseDto = new LoginResponseDto();
        loginResponseDto.setToken(token);
        return loginResponseDto;
    }

    @PostMapping("/register")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public String register(@RequestBody RegistrationRequestDto dto, Authentication authentication){
        String currentUsername = authentication.getName();

        User currentUser = userRepository.findByUsername(currentUsername).orElseThrow(() -> new RuntimeException( "Logged in User not found"));

        String result = authService.register(dto, currentUser);

        return result;


    }

 }
