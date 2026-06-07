package ra.edu.Bai2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.Bai2.entity.Role;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(String roleName);
}
