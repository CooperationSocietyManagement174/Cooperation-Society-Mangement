package Teste.Final.demo.CooperativeMagmentSystem.Role;

import Teste.Final.demo.CooperativeMagmentSystem.Exception.DuplicateResourceException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService{
    private final RoleRepository repository;

    public  List<Role> getAllRoles(){
        return repository.findAll();
    }
    public Role getRoleById(Long id){
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Role not found"+id));
    }
    public Role saveRole(Role role){
        if (repository.existsByRoleName(role.getRoleName())){
            throw  new DuplicateResourceException("Role already exists");
        }
        return repository.save(role);
    }
    public Role updateRole(Long id, Role role){
        Role existing=getRoleById(id);

        existing.setRole_id(role.getRole_id());
        existing.setDescription(role.getDescription());

        return  repository.save(existing);
    }
    public void deleteRole(Long id){
        repository.deleteById(id);
    }

}
