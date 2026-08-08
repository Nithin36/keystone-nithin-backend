package com.ziddio.keystone.Controller;

import com.ziddio.keystone.domain.dto.UserDto;
import com.ziddio.keystone.domain.dto.auth.AuthLoginDto;
import com.ziddio.keystone.domain.dto.auth.AuthLogoutDto;
import com.ziddio.keystone.domain.dto.auth.AuthResponseDto;
import com.ziddio.keystone.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> register(
            @Valid @RequestBody UserDto request) {

        AuthResponseDto response =
                authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(
            @Valid @RequestBody AuthLoginDto request) {

        AuthResponseDto response =
                authService.login(request);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/logout")
    public ResponseEntity<AuthLogoutDto> logout() {

        AuthLogoutDto response =
                authService.logout();

        return ResponseEntity.ok(response);
    }
}
