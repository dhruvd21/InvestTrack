package com.example.spring_gladiator.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class InvestmentInquiry {

    @Id
    @GeneratedValue
    private long inquiryId;
    @ManyToOne
    @JoinColumn(name="userId",nullable=false)
    private User user;
    @ManyToOne
    @JoinColumn(name="investmentId",nullable=false)
    private Investment investment;
    private String message;
    private String status;
    private String priority;
    private LocalDateTime inquiryDate; 
    private LocalDateTime responseDate;
    private String adminResponse;
    private String contactDetails;

    @Override
    public String toString() {
        return "InvestmentInquiry [inquiryId=" + inquiryId + ", user=" + user + ", investment=" + investment
                + ", message=" + message + ", status=" + status + ", priority=" + priority + ", inquiryDate="
                + inquiryDate + ", responseDate=" + responseDate + ", adminResponse=" + adminResponse
                + ", contactDetails=" + contactDetails + "]";
    }

    public InvestmentInquiry() {
    }

    public InvestmentInquiry(long inquiryId, User user, Investment investment, String message, String status,
            String priority, LocalDateTime inquiryDate, LocalDateTime responseDate, String adminResponse,
            String contactDetails) {
        this.inquiryId = inquiryId;
        this.user = user;
        this.investment = investment;
        this.message = message;
        this.status = status;
        this.priority = priority;
        this.inquiryDate = inquiryDate;
        this.responseDate = responseDate;
        this.adminResponse = adminResponse;
        this.contactDetails = contactDetails;
    }
    
    public long getInquiryId() {
        return inquiryId;
    }
    public void setInquiryId(long inquiryId) {
        this.inquiryId = inquiryId;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public Investment getInvestment() {
        return investment;
    }
    public void setInvestment(Investment investment) {
        this.investment = investment;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public LocalDateTime getInquiryDate() {
        return inquiryDate;
    }
    public void setInquiryDate(LocalDateTime inquiryDate) {
        this.inquiryDate = inquiryDate;
    }
    public LocalDateTime getResponseDate() {
        return responseDate;
    }
    public void setResponseDate(LocalDateTime responseDate) {
        this.responseDate = responseDate;
    }
    public String getAdminResponse() {
        return adminResponse;
    }
    public void setAdminResponse(String adminResponse) {
        this.adminResponse = adminResponse;
    }
    public String getContactDetails() {
        return contactDetails;
    }
    public void setContactDetails(String contactDetails) {
        this.contactDetails = contactDetails;
    }
}
