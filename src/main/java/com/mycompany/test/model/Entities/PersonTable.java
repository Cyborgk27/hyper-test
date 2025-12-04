package com.mycompany.test.model.Entities;

import java.sql.Connection;
import java.sql.Statement;

/**
 *
 * @author slend
 */
public class PersonTable {

    public static void createTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS person (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                ci TEXT NOT NULL,
                name TEXT NOT NULL,
                lastname TEXT NOT NULL,
                age INTEGER NOT NULL
            );
        """;

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Tabla PERSON creada correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
