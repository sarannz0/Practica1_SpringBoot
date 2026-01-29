package com.sara.taller_app.domain.ports;

import java.util.List;
import java.util.Optional;

import com.sara.taller_app.domain.model.Person;

public interface PersonRepositoryPort {
    List<Person> findAll();
    Optional<Person> findById(String id);
    Person save(Person person);
    Optional<Person> update(String id, Person person);
    Optional<Person> deleteById(String id);
}
