package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.service.EmailService;
import com.example.demo.service.UserService;


import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private EmailService emailService;

    @GetMapping("/id/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.findUserById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PutMapping("/update")
    public ResponseEntity<User> updateUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(user.getId(), user));
    }

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User newUser) {
        return ResponseEntity.ok(userService.registerUser(newUser));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        return ResponseEntity.ok(userService.findUserByEmail(email));
    }

    @GetMapping("/cin/{cin}")
    public ResponseEntity<User> getUserByCin(@PathVariable int cin) {
        return ResponseEntity.ok(userService.findUserByCin(cin));
    }
      
    @PutMapping("/update/{id}")
    public ResponseEntity<User> updatedUser(@PathVariable Long id, @RequestBody User user) {
        
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    @GetMapping("/cin-email")
    public ResponseEntity<User> findByCinAndEmail(@RequestParam int cin,
                                              @RequestParam String email) {

    User user = userService.findByCinAndEmail(cin, email);

    return ResponseEntity.ok(user);
}


    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, Object>> resetPassword(@RequestBody String request) {
    User user = userService.findUserByEmail(request);
    //System.out.println("*********************************"+request);

    if (user != null) {
        //System.out.println(user);
        emailService.sendPasswordResetEmail(request, user);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Un email de réinitialisation de mot de passe a été envoyé, Veuillez vérifier votre boîte de réception.");
        
        return ResponseEntity.ok(response);
    }

    Map<String, Object> errorResponse = new HashMap<>();
    errorResponse.put("success", false);
    errorResponse.put("message", "Aucun utilisateur trouvé avec cet email.");
    
    return ResponseEntity.status(404).body(errorResponse);
}


    
}
