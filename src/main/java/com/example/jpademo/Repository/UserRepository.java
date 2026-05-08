package com.example.jpademo.Repository;

import com.example.jpademo.Model.UserClassSpringBoot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserClassSpringBoot, Long> {

}
