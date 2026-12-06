package com.SpringJPA.JPADemo.Repository;

import com.SpringJPA.JPADemo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
