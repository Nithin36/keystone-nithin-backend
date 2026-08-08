package com.ziddio.keystone.service;

import com.ziddio.keystone.domain.dto.UserDto;
import com.ziddio.keystone.domain.dto.auth.AuthLoginDto;
import com.ziddio.keystone.domain.dto.auth.AuthLogoutDto;
import com.ziddio.keystone.domain.dto.auth.AuthResponseDto;
import com.ziddio.keystone.domain.entity.User;
import com.ziddio.keystone.enums.PermissionType;
import com.ziddio.keystone.exception.ResourceNotFoundException;
import com.ziddio.keystone.repository.UserRepository;
import com.ziddio.keystone.security.CustomUserDetails;
import com.ziddio.keystone.security.JwtService;
import com.ziddio.keystone.security.RolePermission;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    public AuthResponseDto register(UserDto request) {

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRoletype(request.getRoletype());

        userRepository.save(user);

        String token = jwtService.generateToken(new CustomUserDetails(user));

        return AuthResponseDto.builder()
                .token(token)
                .build();
    }

    public AuthResponseDto login(AuthLoginDto request){

        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(

                        request.getEmail(),

                        request.getPassword()

                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Email not found :"+request.getEmail()));
               // .orElseThrow(new ResourceNotFoundException(request.getEmail()));

        List<PermissionType> permissions =
                new ArrayList<>(
                        RolePermission.getPermissions(
                                user.getRoletype()
                        )
                );

        UserDto loginUser =  UserDto.builder()
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .password(user.getPassword())
                .roletype(user.getRoletype())
                .permissions(permissions)
        .build();
        String token = jwtService.generateToken(new CustomUserDetails(user));

        return AuthResponseDto.builder()
                .token(token)
                .user(loginUser)
                .build();
    }
    public AuthLogoutDto logout(){
        return  AuthLogoutDto.builder().message("logout scucessfully").build();
    }
}
