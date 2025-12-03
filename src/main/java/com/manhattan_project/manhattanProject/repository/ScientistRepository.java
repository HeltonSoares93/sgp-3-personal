package com.manhattan_project.manhattanProject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manhattan_project.manhattanProject.model.Scientist;

@Repository
public interface ScientistRepository extends JpaRepository<Scientist, Long>{

  List<Scientist> findBySpecialityContainingIgnoreCase(String speciality);

  List<Scientist> findByNameContainingIgnoreCase(String name);

  List<Scientist> findByCity(String city);
  
  List<Scientist> findByCountry(String country);

}
