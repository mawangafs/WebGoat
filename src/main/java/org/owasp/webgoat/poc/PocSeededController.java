package org.owasp.webgoat.poc;

import java.sql.*;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// PoC only: seeded finding for the ASPM vendor evaluation. Not part of WebGoat.
@RestController
public class PocSeededController {
  @Autowired private DataSource dataSource;

  @GetMapping("/poc/user")
  public String find(@RequestParam String name) throws SQLException {
    try (Connection c = dataSource.getConnection(); Statement s = c.createStatement()) {
      ResultSet rs = s.executeQuery("SELECT * FROM users WHERE name = '" + name + "'"); // seeded SQL injection
      return rs.next() ? rs.getString(1) : "none";
    }
  }
}
