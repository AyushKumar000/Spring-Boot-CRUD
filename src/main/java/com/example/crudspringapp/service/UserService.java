package com.example.crudspringapp.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.crudspringapp.model.User;
import com.example.crudspringapp.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository repo;

    public User addUser (User user){
        return repo.save(user);
    }

    public List<User>getUsers(){
        return repo.findAll();
    }
    public User updateUser (int id, User newUser){
        User user = repo.findById(id).orElseThrow();

        user.setName(newUser.getName());
        user.setEmail(newUser.getEmail());
        return repo.save(user);
    }

    public void deleteUser(int id ){
        repo.deleteById(id);
    }
}
