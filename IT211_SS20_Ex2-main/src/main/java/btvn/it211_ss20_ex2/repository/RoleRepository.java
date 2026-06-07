package btvn.it211_ss20_ex2.repository;

import btvn.it211_ss20_ex2.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}