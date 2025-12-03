package com.manhattan_project.manhattanProject.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manhattan_project.manhattanProject.model.Scientist;
import com.manhattan_project.manhattanProject.service.ScientistService;

@RestController
@RequestMapping("/sci")
public class ScientistController {

  @Autowired
  private ScientistService service;

  @GetMapping
  public ResponseEntity<List<Scientist>> listScientist() {
    return ResponseEntity.ok().body(service.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Optional<Scientist>> findById(@PathVariable("id") Long id) {
    return ResponseEntity.ok().body(service.findById(id));
  }

  @GetMapping("/search-name")
  public ResponseEntity<List<Scientist>> findByName(@RequestParam("name") String name) {
    return ResponseEntity.ok().body(service.findByName(name));
  }

  @GetMapping("/search-speciality")
  public ResponseEntity<List<Scientist>> findBySpeciality(@RequestParam("speciality") String speciality) {
    return ResponseEntity.ok().body(service.findBySpeciality(speciality));
  }

}
