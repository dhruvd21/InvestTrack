package com.example.spring_gladiator.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_gladiator.model.Investment;


public interface InvestmentRepo extends JpaRepository<Investment,Long>{
    public List<Investment> findByTypeIgnoreCase(String type);
    public List<Investment> findByStatusIgnoreCase(String status);
    public List<Investment> findByNameContainingIgnoreCase(String keyword);
}