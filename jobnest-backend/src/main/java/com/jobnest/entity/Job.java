package com.jobnest.entity;



import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="jobs")
@AttributeOverride(name="id",column = @Column(name="job_id"))

@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@ToString

public class Job extends BaseEntity{
	
	@NonNull
	@Column(length = 100,nullable = false)
	private String description;
	
	@Enumerated(EnumType.STRING)
	@Column(name="job_type")
	private JobType jobtype;
	
	
	@NonNull
	@Column(length = 50,nullable = false)
	private String location;
	
	@NonNull
	@Column(name="required_experance_years",nullable = false)
	private Integer requiredexperanceyears;
	
	@NonNull
	@Column(nullable = false)
	private Integer salary;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private JobStatus status=JobStatus.AVAILABLE;
	
	@NonNull
	@Column(length=50,nullable = false)
	private String title;
	
	@ManyToOne
	@JoinColumn(name="company_id",nullable = false)
	private Company mycompany;
	
	
	
	@ManyToMany
	@JoinTable(name="mu_jobskills",
	joinColumns = @JoinColumn(name="job_id"),
	inverseJoinColumns = @JoinColumn(name="skill_id"))
	private Set<Skill> skills=new HashSet<>();

}
