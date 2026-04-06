package com.example.UserService.repo;

import com.example.UserService.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRegisterRepository extends JpaRepository<User,Long>{

    Optional<User> findByusername(String userName);
    @Query(value = "select t from User t where t.email = :email")
    List<User> findByEmail(@Param("email") String email);
}
