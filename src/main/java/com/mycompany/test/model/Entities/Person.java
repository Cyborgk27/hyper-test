package com.mycompany.test.model.Entities;

/**
 *
 * @author slend
 */
public class Person {

    private Long id;
    private String ci;
    private String name;
    private String lastname;
    private int age;

    public Person() {
    }

    public Person(Long id, String ci, String name, String lastname, int age) {
        this.id = id;
        this.ci = ci;
        this.name = name;
        this.lastname = lastname;
        this.age = age;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

