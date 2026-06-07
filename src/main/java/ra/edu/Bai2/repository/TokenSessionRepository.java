package ra.edu.Bai2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.Bai2.entity.TokenSession;

import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository extends JpaRepository<TokenSession, Long> {
    Optional<TokenSession> findByRefreshTokenValue(String refreshTokenValue);

    List<TokenSession> findAllByAccount_Id(Long accountId);
}
