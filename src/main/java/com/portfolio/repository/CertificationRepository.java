package com.portfolio.repository;

import com.portfolio.model.Certification;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CertificationRepository {

    private final JdbcTemplate jdbcTemplate;

    public CertificationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Certification> findAll() {
        String sql = "SELECT * FROM certification ORDER BY id DESC";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Certification c = new Certification();
            c.setId(rs.getInt("id"));
            c.setTitle(rs.getString("title"));
            c.setIssuer(rs.getString("issuer"));
            c.setYear(rs.getString("year"));
            c.setLink(rs.getString("link"));
            return c;
        });
    }

    public void save(Certification cert) {
        String sql = "INSERT INTO certification (title, issuer, year, link) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(
                sql,
                cert.getTitle(),
                cert.getIssuer(),
                cert.getYear(),
                cert.getLink()
        );
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM certification WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
