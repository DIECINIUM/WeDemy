package com.WeDemy.wedemy_demo.repository;

import com.WeDemy.wedemy_demo.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, String> {
    Optional<Admin> findAdminByUserName(String userName);
}
