package com.example.spring_gladiator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.spring_gladiator.model.InvestmentInquiry;

public interface InvestmentInquiryRepo extends JpaRepository<InvestmentInquiry,Long> 
{
    @Query("select t from InvestmentInquiry t where t.user.userId=:userId")
    List<InvestmentInquiry> getbyuserid(long userId);

    @Query("select t from InvestmentInquiry t where t.investment.investmentId=:investmentId")
    List<InvestmentInquiry> getByInvestmentId(long investmentId);

    @Query("select t from InvestmentInquiry t where t.status='pending'")
    List<InvestmentInquiry> findunresolved();
    
    // @Query("select t from InvestmentInquiry t where t.priority=:priority")
    List<InvestmentInquiry> findByPriority(String priority);
}
