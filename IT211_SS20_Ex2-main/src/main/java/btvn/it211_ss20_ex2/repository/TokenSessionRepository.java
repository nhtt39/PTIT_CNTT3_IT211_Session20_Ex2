package btvn.it211_ss20_ex2.repository;

import btvn.it211_ss20_ex2.entity.Account;
import btvn.it211_ss20_ex2.entity.TokenSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository extends JpaRepository<TokenSession, Long> {

    Optional<TokenSession> findByRefreshTokenValueAndIsRevokedFalseAndIsExpiredFalse(
            String refreshTokenValue
    );

    List<TokenSession> findAllByAccountAndIsRevokedFalseAndIsExpiredFalse(Account account);
}