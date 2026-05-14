package com.example.userservice.controller;
import com.example.userservice.Entity.User;
import com.example.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.userservice.dto.LoginRequest;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;


    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists!");
        }


        if (user.getWalletBalance() == null) {
            user.setWalletBalance(BigDecimal.ZERO);
        }

        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully!");
    }


    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    @GetMapping("/{id}/wallet")
    public ResponseEntity<BigDecimal> getWalletBalance(@PathVariable Long id) {
        Optional<User> user = userRepository.findById(id);
        return user.map(value -> ResponseEntity.ok(value.getWalletBalance()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping("/{id}/wallet/add")
    public ResponseEntity<String> addFunds(@PathVariable Long id, @RequestParam BigDecimal amount) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = optionalUser.get();
        user.setWalletBalance(user.getWalletBalance().add(amount));
        userRepository.save(user);

        return ResponseEntity.ok("Funds added successfully. New balance: $" + user.getWalletBalance());
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/wallet/deduct")
    public ResponseEntity<String> deductFunds(@PathVariable Long id,
                                              @RequestParam BigDecimal amount) {
        Optional<User> optionalUser = userRepository.findById(id);

        if (optionalUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = optionalUser.get();

        if (user.getWalletBalance().compareTo(amount) < 0) {
            return ResponseEntity.badRequest().body("Insufficient balance");
        }

        user.setWalletBalance(user.getWalletBalance().subtract(amount));
        userRepository.save(user);

        return ResponseEntity.ok("Amount deducted successfully. New balance: $" + user.getWalletBalance());
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {

        Optional<User> optionalUser = userRepository.findByUsername(loginRequest.getUsername());

        if (optionalUser.isEmpty()) {
            return ResponseEntity.badRequest().body("Invalid username or password");
        }

        User user = optionalUser.get();

        if (!user.getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid username or password");
        }

        return ResponseEntity.ok(user);
    }
}
