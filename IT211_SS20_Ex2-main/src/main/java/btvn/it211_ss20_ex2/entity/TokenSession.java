package btvn.it211_ss20_ex2.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "token_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String refreshTokenValue;

    private Boolean isRevoked;

    private Boolean isExpired;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;
}