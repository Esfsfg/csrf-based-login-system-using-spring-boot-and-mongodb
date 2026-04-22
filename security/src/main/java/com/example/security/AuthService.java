package com.example.security;

import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.util.Set;

@Service
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;

    public AuthService(UserRepository repo,
                       PasswordEncoder encoder,
                       AuthenticationManager authManager) {
        this.repo = repo;
        this.encoder = encoder;
        this.authManager = authManager;
    }

   public void registerAndLogin(String username, String password, HttpServletRequest request) {

    User user = new User();
    user.setUsername(username);
    user.setPassword(encoder.encode(password));
    user.setRoles(Set.of("ROLE_USER"));

    repo.save(user);

    // authenticate
    Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(username, password)
    );

    // set authentication
    SecurityContextHolder.getContext().setAuthentication(auth);

    // ✅ VERY IMPORTANT (store in session)
    HttpSession session = request.getSession(true);
    session.setAttribute(
            HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
            SecurityContextHolder.getContext()
    );
}

}

