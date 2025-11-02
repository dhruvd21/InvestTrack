package com.example.spring_gladiator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.spring_gladiator.model.Feedback;



public interface FeedbackRepo extends JpaRepository<Feedback, Long> {
    @Query("select f from Feedback f where f.user.userId = :id")
    List<Feedback> findByUserId(@Param("id") long id);

    @Query("select f from Feedback f where f.investment.investmentId = :id")
    List<Feedback> findByInvestmentId(@Param("id") long id);
}