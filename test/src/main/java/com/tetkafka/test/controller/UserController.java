package com.tetkafka.test.controller;



import com.tetkafka.test.dto.LoginRequest;
import com.tetkafka.test.dto.RegisterRequest;
import com.tetkafka.test.dto.UserResponse;
import com.tetkafka.test.entity.User;
import com.tetkafka.test.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // ✅ Register a new user
    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@RequestBody RegisterRequest registerRequest) {
        System.out.println("kkkkkk");
        String token = userService.register(registerRequest);
        return ResponseEntity.ok(new UserResponse("User registered successfully", "12"));
    }

    // ✅ Login existing user
    @PostMapping("/login")
    public ResponseEntity<UserResponse> loginUser(@RequestBody LoginRequest loginRequest) {
        String token = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
        return ResponseEntity.ok(new UserResponse("Login successful", token));
    }

    // ✅ Example of secured endpoint
    @GetMapping("/profile")
    public ResponseEntity<String> getProfile() {
        return ResponseEntity.ok("Access granted: User profile details here!");
    }
}
