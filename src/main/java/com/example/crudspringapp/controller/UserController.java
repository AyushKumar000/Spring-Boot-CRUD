package com.example.crudspringapp.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;
import com.example.crudspringapp.model.User;
import com.example.crudspringapp.service.UserService;
@RestController
@RequestMapping("/users")

public class UserController {
    @Autowired
    private UserService service;
   private UserService userService;

    @PostMapping
    public User addUser (@Valid @RequestBody User user){
        return service.addUser(user);
    }
    @GetMapping
    public List<User> getUsers(){
        return service.getUsers();
    }
    @PutMapping("/{id}")
    public User updateUser (@PathVariable int id , @RequestBody User user){
        return service.updateUser(id , user);
    }
    @DeleteMapping("/{id}")
        public String deleteUser(@PathVariable int id){
        service.deleteUser(id);
        return "Deleted successfully";
    }
@PostMapping("/{bulk}")
    public List<User> addUsers( @Valid @RequestBody List<User>users){
        return  users.stream().map(service::addUser).toList();
}



}
