package btvn.it211_ss20_ex2.service;

import btvn.it211_ss20_ex2.dto.*;
import btvn.it211_ss20_ex2.entity.*;
import btvn.it211_ss20_ex2.repository.*;
import btvn.it211_ss20_ex2.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AccountRepository accountRepository;
    private final TokenSessionRepository tokenSessionRepository;
    private final JwtService jwtService;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        Account account = accountRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        String accessToken = jwtService.generateAccessToken(account);
        String refreshToken = jwtService.generateRefreshToken(account);

        TokenSession tokenSession = TokenSession.builder()
                .refreshTokenValue(refreshToken)
                .isRevoked(false)
                .isExpired(false)
                .account(account)
                .build();

        tokenSessionRepository.save(tokenSession);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public AuthResponse refresh(RefreshTokenRequest request) {
        TokenSession tokenSession = tokenSessionRepository
                .findByRefreshTokenValueAndIsRevokedFalseAndIsExpiredFalse(
                        request.getRefreshToken()
                )
                .orElseThrow(() -> new RuntimeException("Refresh token invalid"));

        String username = jwtService.extractUsername(request.getRefreshToken());

        Account account = accountRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        String newAccessToken = jwtService.generateAccessToken(account);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(tokenSession.getRefreshTokenValue())
                .build();
    }

    public void logout(String refreshToken) {
        String username = jwtService.extractUsername(refreshToken);

        Account account = accountRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        tokenSessionRepository.findAllByAccountAndIsRevokedFalseAndIsExpiredFalse(account)
                .stream()
                .peek(tokenSession -> {
                    tokenSession.setIsRevoked(true);
                    tokenSession.setIsExpired(true);
                })
                .forEach(tokenSessionRepository::save);

        SecurityContextHolder.clearContext();
    }
}