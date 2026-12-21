package com.WeDemy.wedemy_demo.repository;

import com.WeDemy.wedemy_demo.entity.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<MyUser, String> {
    Optional<MyUser> findUserByUserName(String userName);
}