package com.serfinsa.backend.services.impl;

import com.serfinsa.backend.models.dtos.LoginRequest;
import com.serfinsa.backend.models.dtos.LoginResponse;
import com.serfinsa.backend.models.entities.User;
import com.serfinsa.backend.repositories.UserRepository;
import com.serfinsa.backend.services.AuthService;
import com.serfinsa.backend.utils.CustomException;
import com.serfinsa.backend.utils.ErrorType;
import com.serfinsa.backend.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getEmail(),
                    loginRequest.getPassword()
                )
            );

            User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new CustomException("Usuario no encontrado", ErrorType.USER_NOT_FOUND));

            String token = jwtUtils.generateToken(user);

            List<String> roles = user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

            return new LoginResponse(
                token,
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                roles
            );

        } catch (Exception e) {
            throw new CustomException("Credenciales inválidas", ErrorType.INVALID_CREDENTIALS);
        }
    }

    @Override
    public void logout(String token) {
        // En una implementación más robusta, podrías invalidar el token
        // agregándolo a una lista negra o usando Redis
        // Por simplicidad, solo retornamos éxito
    }
}
