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
@Table(name="JRTP_TRAVELPLAN")
@Data

public class TravelPlan {
	
	@Id
	@GeneratedValue(generator = "gen1",strategy = GenerationType.AUTO)
	@Column(name="PLAN_ID",length = 20)
	private Integer plan_Id;
	@Column(name="PLAN_NAME",length = 20)
	private String plan_Name;
	@Column(name="PLAN_DESCRIPTION",length = 20)
	private String planDescription;
	@Column(name="PLAN_MINAMT",length = 20)
	private double paln_MinAmount;
	@Column(name="PLAN_STATUS",length = 20)
	private String activeSw;
	
//	 meta INfo

	@Column(name="PLAN_CREATEDBY",length = 20)
	private String createdby;
	
	@Column(name="PLAN_UpDATEDBY",length = 20)
	private String updatedby;
	
	@UpdateTimestamp
	@Column(name="PLAN_UPDATEDTIME",length = 30,insertable = false)
	private LocalDateTime updatedTime;
	
	@CreationTimestamp
	@Column(name="PLAN_CREATEDTIME",length = 30,updatable = false)
	private LocalDateTime createdTime;
	
	@Column(name="CATEGEORY_ID",length = 30)
	 private String catgeoryId;
	 
	

}
