package com.fullstackproject.stayscape.repository;

import com.fullstackproject.stayscape.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
