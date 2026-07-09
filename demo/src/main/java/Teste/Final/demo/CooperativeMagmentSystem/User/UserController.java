package Teste.Final.demo.CooperativeMagmentSystem.User;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private  final UserService service;


    @GetMapping
    public ResponseEntity<List<User>> getAll(){
        return ResponseEntity.ok(service.getAllUsers());
    }

    @GetMapping("/{id}")
    public  ResponseEntity<User> getById (@PathVariable Long id ){
        return  ResponseEntity.ok(service.getUserById(id));
    }
    @PostMapping
    public ResponseEntity<User> save( @Valid @RequestBody  User user ){
        return ResponseEntity.ok(service.saveUser(user));
    }
    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable  Long id ,@RequestBody User user){

        return ResponseEntity.ok(service.updateUser(id,user));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<String> delete(@PathVariable Long id){
        service.deleteUser(id);
        return  ResponseEntity.ok("Delete User Successfully");
    }


}
