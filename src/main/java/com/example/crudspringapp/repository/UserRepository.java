package com.example.crudspringapp.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.crudspringapp.model.User;
public interface UserRepository extends JpaRepository<User , Integer> {
}
