// package com.factoryiq;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.http.HttpStatus;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.server.ResponseStatusException;
// import java.util.Map;

// @RestController
// @RequestMapping("/api/auth")
// public class AuthController {
//     @Value("${app.login.username}") private String username;
//     @Value("${app.login.password}") private String password;

//     @PostMapping("/login")
//     public Map<String, String> login(@RequestBody Map<String, String> body) {
//         if (!username.equals(body.get("username")) || !password.equals(body.get("password")))
//             throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong username or password");
//         return Map.of("username", username);
//     }
// }
