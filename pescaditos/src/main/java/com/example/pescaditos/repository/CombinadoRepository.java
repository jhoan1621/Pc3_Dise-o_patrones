package com.example.pescaditos.repository;

import com.example.pescaditos.model.Combinado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CombinadoRepository extends JpaRepository<Combinado, Integer> {
}