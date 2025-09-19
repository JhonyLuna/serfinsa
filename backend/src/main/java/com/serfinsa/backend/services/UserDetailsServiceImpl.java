package com.serfinsa.backend.services;

import com.serfinsa.backend.models.entities.User;
import com.serfinsa.backend.repositories.UserRepository;
import com.serfinsa.backend.utils.CustomException;
import com.serfinsa.backend.utils.ErrorType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException("Usuario no encontrado con email: " + email, ErrorType.USER_NOT_FOUND));

        return user;
    }
}
