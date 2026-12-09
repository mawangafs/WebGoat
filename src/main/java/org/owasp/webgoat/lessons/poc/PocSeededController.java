/*
 * SPDX-FileCopyrightText: Copyright © 2026 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.poc;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.owasp.webgoat.container.LessonDataSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Aikido PoC: deliberately vulnerable endpoint used to evaluate a security scanner. The user
 * supplied {@code lastName} is concatenated straight into the SQL query (SQL injection). Do not
 * fix: this is intentional seeded test data.
 */
@RestController
public class PocSeededController {

  private final LessonDataSource dataSource;

  public PocSeededController(LessonDataSource dataSource) {
    this.dataSource = dataSource;
  }

  @GetMapping("/poc/seeded/employees")
  public ResponseEntity<List<String>> findEmployees(@RequestParam String lastName) {
    String query =
        "SELECT first_name, last_name FROM employees WHERE last_name = '" + lastName + "'";
    List<String> names = new ArrayList<>();
    try (var connection = dataSource.getConnection();
        Statement statement = connection.createStatement()) {
      ResultSet results = statement.executeQuery(query);
      while (results.next()) {
        names.add(results.getString("first_name") + " " + results.getString("last_name"));
      }
      return ResponseEntity.ok(names);
    } catch (SQLException e) {
      return ResponseEntity.internalServerError().body(List.of(e.getMessage()));
    }
  }
}
