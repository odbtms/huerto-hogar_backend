package com.huerto_hogar.huerto.hogar.controller;

import com.huerto_hogar.huerto.hogar.dto.auth.AuthResponse;
import com.huerto_hogar.huerto.hogar.dto.auth.LoginRequest;
import com.huerto_hogar.huerto.hogar.dto.auth.RegisterRequest;
import com.huerto_hogar.huerto.hogar.dto.user.UserResponse;
import com.huerto_hogar.huerto.hogar.model.User;
import com.huerto_hogar.huerto.hogar.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(@AuthenticationPrincipal User user) {
        UserResponse response = authService.getCurrentUser(user);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        // En una implementación con JWT stateless, el logout se maneja en el cliente
        // eliminando el token. Aquí podríamos agregar el token a una blacklist si fuera necesario.
        return ResponseEntity.noContent().build();
    }
}
