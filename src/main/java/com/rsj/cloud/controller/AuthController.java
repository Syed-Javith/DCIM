package com.rsj.cloud.controller;

import com.rsj.cloud.dto.AuthResponse;
import com.rsj.cloud.dto.LoginRequest;
import com.rsj.cloud.dto.PlainResponse;
import com.rsj.cloud.model.uac.RefreshToken;
import com.rsj.cloud.model.uac.Role;
import com.rsj.cloud.model.uac.User;
import com.rsj.cloud.repository.UserRepository;
import com.rsj.cloud.security.JwtUtil;
import com.rsj.cloud.service.impl.RefreshTokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final RefreshTokenService refreshTokenService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder encoder;

    @PostMapping("/register")
    public String register(@RequestBody LoginRequest req) {
        String encoded = encoder.encode(req.password());
        User user = User.builder()
                .username(req.username())
                .password(encoded)
                .roles(Set.of(Role.ADMIN))
                .build();
        userRepo.save(user);
        System.out.println(req.password() + " " + encoded);
        return "User registered!";
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        User user = userRepo.findByUsername(req.username());
        if (encoder.matches(req.password(), user.getPassword())) {
            String token = jwtUtil.generateToken(req.username());
            Authentication authenticationRequest = UsernamePasswordAuthenticationToken.unauthenticated(req.username(), req.password());
            Authentication authenticationResponse = authManager.authenticate(authenticationRequest);
            SecurityContextHolder.getContext().setAuthentication(authenticationResponse);
            return new ResponseEntity<>(new AuthResponse(token, user.getRoles()), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @GetMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            new SecurityContextLogoutHandler().logout(request, response, authentication);
            User user = (User) authentication.getPrincipal();
            refreshTokenService.removeRefreshToken(user);
        }
        return new ResponseEntity<>(new PlainResponse("Logout successful"), HttpStatus.OK);
    }

    @GetMapping("/refresh-token/request")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> generateRefreshToken() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            org.springframework.security.core.userdetails.User user = (org.springframework.security.core.userdetails.User) authentication.getPrincipal();
            RefreshToken token = refreshTokenService.createToken(user.getUsername());
            return new ResponseEntity<>(new PlainResponse(token.getToken()), HttpStatus.OK);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @GetMapping("/refresh-token/revoke")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> revokeRefreshToken(@RequestBody User user) {
       String userName = user.getUsername();
       user = userRepo.findByUsername(userName);
       refreshTokenService.removeRefreshToken(user);
       return new ResponseEntity<>(new PlainResponse("Refresh token revoked"), HttpStatus.OK);
    }
}