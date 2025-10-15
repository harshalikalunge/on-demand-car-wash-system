package com.example.washerservice.repository;




import com.example.washerservice.entity.Washer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WasherRepository extends JpaRepository<Washer, Long> {
}

