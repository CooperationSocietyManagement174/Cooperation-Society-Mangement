package Teste.Final.demo.CooperativeMagmentSystem.User;

import Teste.Final.demo.CooperativeMagmentSystem.Exception.DuplicateResourceException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private  final  UserRepository userRepository;

    public List<User> getAllUsers(){
        return  userRepository.findAll();
    }
    public User getUserById(Long id){
        return  userRepository.findById(id).orElseThrow(()-> new RuntimeException("user not found"+id));
    }
    public  User saveUser(User user){
        if (userRepository.existsByUsername(user.getUsername())){
            throw new DuplicateResourceException("Username already exists");
        }
        if (userRepository.existsByEmail(user.getEmail())){
            throw new DuplicateResourceException("Email was taken");
        }
        return userRepository.save(user);
    }

    public User updateUser(Long id,User user){
        User existing = getUserById(id);

        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());
        existing.setPassword(user.getPassword());
        existing.setRole(user.getRole());
        existing.setStatus(user.getStatus());

        return  userRepository.save(existing);

    }
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }




}
