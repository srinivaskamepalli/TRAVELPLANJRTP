package com.nt.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="JRTP_PLANCATEGEORY")
@Data
public class PlanCategeory {    //swagger-ui.html  (we can paste in browser
    @Id
    @GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
    @Column(name="plan_Id",length = 20)
	private Integer plan_id;
    
    @Column(name="plan_NAME",length = 30)
	private String categeory_Name;
	
	
//	META DATA
	
	@Column(name="PLAN_CREATEDBY",length = 20)
	private String createdby;
	
	@Column(name="PLAN_UPDATEDBY",length = 20)
	private String updatedby;
	
	@UpdateTimestamp
	@Column(name="PLAN_UPDATEDTIME",length = 30,insertable = false)
	private LocalDateTime updatedTime;
	
	@CreationTimestamp
	@Column(name="PLAN_CREATEDTIME",length = 30,updatable = false)
	private LocalDateTime createdTime;
	
}
