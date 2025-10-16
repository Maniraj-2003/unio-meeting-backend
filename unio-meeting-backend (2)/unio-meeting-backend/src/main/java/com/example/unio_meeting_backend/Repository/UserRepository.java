package com.example.unio_meeting_backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.unio_meeting_backend.Entity.User;
@Repository
public interface UserRepository extends JpaRepository<User, Long>{

	User getById(long i);

}
