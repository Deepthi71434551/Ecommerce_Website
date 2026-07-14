package com.example.demo.serviceimpl;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.springframework.stereotype.Service;
@Service
public class UserServiceimpl implements UserService {
    private final UserRepository repo;
    public UserServiceimpl(UserRepository repo){this.repo=repo;}
    public User register(User user){return repo.save(user);}
    public User login(String email,String password){return repo.findByEmail(email).filter(u->u.getPassword().equals(password)).orElse(null);}
    public boolean emailExists(String email){return repo.existsByEmail(email);}
}
