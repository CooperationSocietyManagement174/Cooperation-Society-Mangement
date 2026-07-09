package Teste.Final.demo.CooperativeMagmentSystem.Role;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roled")
@RequiredArgsConstructor
public class RoleController{
    private final RoleService roleService;


    @GetMapping
    public ResponseEntity<List<Role>> getAll(){
        return  ResponseEntity.ok(roleService.getAllRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Role> getById(@PathVariable Long id){
        return  ResponseEntity.ok(roleService.getRoleById(id));
    }

    @PostMapping
    public ResponseEntity<Role> save(
            @RequestBody Role role){
        return ResponseEntity.ok(roleService.saveRole(role));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Role> update(@PathVariable Long id, @RequestBody Role role){
        return  ResponseEntity.ok(roleService.updateRole(id,role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id){

        roleService.deleteRole(id);

        return ResponseEntity.ok("Role deleted successfully");
    }



}
