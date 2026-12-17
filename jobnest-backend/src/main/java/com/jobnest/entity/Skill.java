package com.jobnest.entity;

import org.hibernate.annotations.SecondaryRow;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="skills")

@AttributeOverride(name="id",column = @Column(name="skill_id"))

@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@ToString

@EqualsAndHashCode(of="skillname",callSuper = false)
public class Skill extends BaseEntity {
	@NonNull
   @Column(name="skill_name",unique = true,nullable = false)
   private String skillname ;
	
	private String category;
}
