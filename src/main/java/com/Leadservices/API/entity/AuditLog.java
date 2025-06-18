package com.Leadservices.API.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

//@Data
@Entity
@Table(name = "audit_logs")
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    private Transaction transaction;
    
    private String action;
    private String performedBy;
    private LocalDateTime performedAt = LocalDateTime.now();
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Transaction getTransaction() {
		return transaction;
	}
	public void setTransaction(Transaction transaction) {
		this.transaction = transaction;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getPerformedBy() {
		return performedBy;
	}
	public void setPerformedBy(String performedBy) {
		this.performedBy = performedBy;
	}
	public LocalDateTime getPerformedAt() {
		return performedAt;
	}
	public void setPerformedAt(LocalDateTime performedAt) {
		this.performedAt = performedAt;
	}
    
}
