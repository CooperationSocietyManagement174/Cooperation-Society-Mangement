package Teste.Final.demo.CooperativeMagmentSystem.Role;

import org.springframework.data.jpa.repository.JpaRepository;


public interface RoleRepository extends JpaRepository<Role, Long> {
//    Optional<Role> findByIdRoleName(Long aLong);

    boolean existsByRoleName(String role_name);


}
