package com.jobnest.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="login_details")

@AttributeOverride(name="id",column = @Column(name="user_id"))
@NoArgsConstructor

@RequiredArgsConstructor
@Getter
@Setter
@ToString(exclude = "password")
public class LoginDetails extends BaseEntity {
	
@NonNull
@Column(name="email",unique = true,length = 100)
private String email;

@NonNull
@Column(name="frist_name",length = 50)
private String fristname;

@NonNull
@Column(name="last_name",length = 50)
private String lastname;
	
@NonNull
@Enumerated(EnumType.STRING)
private Role role;


private boolean status = true;
}
