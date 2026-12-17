package com.jobnest.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="job_application",
uniqueConstraints = @UniqueConstraint(columnNames= {"job_id","condidate_id"}))

@AttributeOverrides({
@AttributeOverride(name="id",column=@Column(name="application_id ")),
@AttributeOverride(name="createdOn",column =@Column (name="application_date"))
})

@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class JobApplication extends BaseEntity{

@NonNull
@Column(length = 1000 , name="conver_letter")
private String converLetter;

@Enumerated(EnumType.STRING)
@Column(nullable = false)
private ApplicationStatus status =ApplicationStatus.APPLIED;

@ManyToOne
@JoinColumn(name="job_id",nullable = false)
private Job applyedJob;


@ManyToOne
@JoinColumn(name="candidate_id",nullable = false)
private Candidate applicant;

}
