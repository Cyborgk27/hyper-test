package com.mycompany.test.model.Entities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author slend
 */
public class PersonDao {

    public Person getById(Long id) {
        String sql = "SELECT id, ci, name, lastname, age FROM person WHERE id = ?";

        try (Connection conn = Database.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Person(
                        rs.getLong("id"),
                        rs.getString("ci"),
                        rs.getString("name"),
                        rs.getString("lastname"),
                        rs.getInt("age")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public Person findByCi(String ci) {
        String sql = "SELECT id, ci, name, lastname, age FROM person WHERE ci = ?";

        try (Connection conn = Database.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ci);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Person(
                        rs.getLong("id"),
                        rs.getString("ci"),
                        rs.getString("name"),
                        rs.getString("lastname"),
                        rs.getInt("age")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void insert(Person person) {
        String sql = "INSERT INTO person(ci, name, lastname, age) VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, person.getCi());
            stmt.setString(2, person.getName());
            stmt.setString(3, person.getLastname());
            stmt.setInt(4, person.getAge());

            stmt.executeUpdate();
            System.out.println("Persona insertada correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Person person) throws Exception {

        Person existing = getById(person.getId());

        if (existing == null) {
            throw new Exception("No existe una persona con el ID especificado");
        }

        if (!existing.getCi().equals(person.getCi())) {
            throw new Exception("No puedes cambiar la CI de una persona registrada");
        }

        String sql = "UPDATE person SET name = ?, lastname = ?, age = ? WHERE id = ?";

        try (Connection conn = Database.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, person.getName());
            stmt.setString(2, person.getLastname());
            stmt.setInt(3, person.getAge());
            stmt.setLong(4, person.getId());

            stmt.executeUpdate();
            System.out.println("Persona actualizada correctamente");

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public List<Person> GetPersons(PersonFilter filter) {
        List<Person> persons = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT id, ci, name, lastname, age FROM person WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        if (filter.getCi() != null && !filter.getCi().isBlank()) {
            sql.append(" AND ci = ?");
            params.add(filter.getCi());
        }

        if (filter.getName() != null && !filter.getName().isBlank()) {
            sql.append(" AND LOWER(name) LIKE ?");
            params.add("%" + filter.getName().toLowerCase() + "%");
        }

        if (filter.getLastname() != null && !filter.getLastname().isBlank()) {
            sql.append(" AND LOWER(lastname) LIKE ?");
            params.add("%" + filter.getLastname().toLowerCase() + "%");
        }

        if ("asc".equalsIgnoreCase(filter.getSortAge())) {
            sql.append(" ORDER BY age ASC");
        } else if ("desc".equalsIgnoreCase(filter.getSortAge())) {
            sql.append(" ORDER BY age DESC");
        }

        try (Connection conn = Database.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                persons.add(new Person(
                        rs.getLong("id"),
                        rs.getString("ci"),
                        rs.getString("name"),
                        rs.getString("lastname"),
                        rs.getInt("age")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return persons;
    }

    public void delete(Long id) {
        String sql = "DELETE FROM person WHERE id = ?";

        try (Connection conn = Database.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();
            System.out.println("Persona eliminada correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
