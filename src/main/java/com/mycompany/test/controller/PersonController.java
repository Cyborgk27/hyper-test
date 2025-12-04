/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.test.controller;

import com.mycompany.test.model.Entities.Person;
import com.mycompany.test.model.Entities.PersonDao;
import com.mycompany.test.model.Entities.PersonFilter;
import java.util.List;

/**
 *
 * @author slend
 */
public class PersonController {

    private final PersonDao dao = new PersonDao();

    public void createPerson(String ci, String name, String lastname, int age) {
        Person existing = dao.findByCi(ci);
        if (existing != null) {
            throw new IllegalArgumentException("El CI ya se encuentra registrado.");
        }

        Person p = new Person(null, ci, name, lastname, age);
        dao.insert(p);
    }

    public void updatePerson(Long id, String ci, String name, String lastname, int age) throws Exception {

        Person existing = dao.getById(id);

        if (existing == null) {
            throw new RuntimeException("No existe una persona con ID " + id);
        }

        if (!existing.getCi().equals(ci)) {
            throw new RuntimeException("No puedes actualizar el CI de una persona.");
        }

        Person updated = new Person(
                id,
                existing.getCi(),
                name,
                lastname,
                age
        );

        dao.update(updated);
    }

    public void deletePerson(Long id) {
        dao.delete(id);
    }

    // -------------- NUEVO ---------------- //
    public List<Person> getPersons(String ci, String name, String lastname, String sortAge) {

        PersonFilter filter = new PersonFilter();

        filter.setCi(ci);
        filter.setName(name);
        filter.setLastname(lastname);
        filter.setSortAge(sortAge); // asc | desc | null

        return dao.GetPersons(filter);
    }
}
