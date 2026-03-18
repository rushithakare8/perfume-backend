package com.datatable.practice.controller;


import com.datatable.practice.entities.User;
import com.datatable.practice.serviceImpl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("admin")
public class AdminController {

    @Autowired
    private UserService userService;

//    @GetMapping("all-users")
//    public ResponseEntity<?> getAllUsers(){
////        List<User> users = userService.getAll();
//    }
}
