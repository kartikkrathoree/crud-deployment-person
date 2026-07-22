package com.example.crud_deployment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.crud_deployment.entity.Person;
import com.example.crud_deployment.error.PersonNotFound;
import com.example.crud_deployment.repository.PersonRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PersonService {

	public final PersonRepository repo;
	
	public List<Person> getAll(){
		return repo.findAll();
	}
	
    public Person createaperson(Person pr) {
    	return repo.save(pr);
    }
	
    public Person getOnePerson(Long id) {
    	return repo.findById(id).orElseThrow(() -> new PersonNotFound("person not found this id : " + id));
    }
}
