package com.jobnest.entity;



import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="company")

@AttributeOverride(name="id",column = @Column(name="company_id"))

@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@ToString
public class Company extends BaseEntity{
	
	@NonNull
	@Column(name="company_name",unique = true,length = 100)
	private String companyname;
	
	@NonNull
	@Column(nullable = false ,length=50)
	private String industry;
	
	@NonNull
	@Column(nullable = false,length=50)
	private String location;
	
	private  boolean status =true;
	
	@OneToOne
	@JoinColumn(name="user_id",nullable = false)
	private LoginDetails myDetails;
	
	
	

}
