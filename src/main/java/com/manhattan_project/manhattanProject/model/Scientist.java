package com.manhattan_project.manhattanProject.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "scientists_tb")
public class Scientist {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false, unique = true)
  private String email;

  @Column(nullable = false)
  private String speciality;

  @Column(nullable = false)
  private LocalDate birthDate;

  @Column(nullable = false)
  private String address;
  
  @Column(nullable = false)
  private String codeZip;

  @Column(nullable = false)
  private String city;

  @Column(nullable = false)
  private String country;
}
