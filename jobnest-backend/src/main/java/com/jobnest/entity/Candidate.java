package com.jobnest.entity;

import java.time.LocalDate;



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
@Table(name="Candidates")
@AttributeOverride(name="id" ,column = @Column(name="Candidate_id"))


@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@ToString
public class Candidate extends BaseEntity {
	
	@NonNull
	@Column(length = 200)
	private String address;
	
	@NonNull
	private LocalDate date;
	
	@NonNull
	@Column(name="higest_qualification")
	private String higestqualification;
	
	@NonNull
	@Column(name="linkdin_url")
	private String linkdinurl;

	@NonNull
	@Column(unique = true,length=15)
	private String phone;
	
	
	
	@Column(name="total_exprience_in_years")
	private Integer totalexprienceinyears;
	
	
	private boolean status=true;
	
	@OneToOne
	@JoinColumn(name="user_id",nullable = false)
	private LoginDetails mydetails;
	
	
}
