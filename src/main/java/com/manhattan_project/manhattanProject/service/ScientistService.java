package com.manhattan_project.manhattanProject.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.manhattan_project.manhattanProject.model.Scientist;
import com.manhattan_project.manhattanProject.repository.ScientistRepository;

@Service
public class ScientistService {

  @Autowired
  private ScientistRepository repository;

  public List<Scientist> findAll() {
    return repository.findAll();
  }

  public List<Scientist> findBySpeciality(String speciality) {
    return repository.findBySpecialityContainingIgnoreCase(speciality);
  }

  public void saveScientist(Scientist scientist) {
    repository.save(scientist);
  }

  public void deleteScientistById(Long id) {
    repository.deleteById(id);
  }

  public Optional<Scientist> findById(Long id) {
    return repository.findById(id);
  }

  public List<Scientist> findByName(String name) {
    return repository.findByNameContainingIgnoreCase(name);
  }

  public List<Scientist> findByCity(String city) {
    return repository.findByCity(city);
  }

  public List<Scientist> findByCountry(String country) {
    return repository.findByCountry(country);
  }

}
