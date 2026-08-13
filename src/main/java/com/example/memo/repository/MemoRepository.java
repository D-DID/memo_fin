package com.example.memo.repository;

import com.example.memo.domain.Memo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class MemoRepository {
    private final JdbcTemplate jdbcTemplate;

    public MemoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Memo save(Memo memo) {
        // DB 저장
        KeyHolder keyHolder = new GeneratedKeyHolder(); //기본키를 반환 받기 위한 객체

        String sql = "INSERT INTO memo(username,contents) VALUES(?,?)";
        jdbcTemplate.update(con -> {
            PreparedStatement preparedStatement = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1, memo.getUsername());
            preparedStatement.setString(2, memo.getContents());
            return preparedStatement;
        }, keyHolder);

        // DB가 생성한 id를 Entity에 반영
        memo.setId(keyHolder.getKey().longValue());

        return memo;
    }

    public List<Memo> findAll() {
        String sql = "SELECT * FROM memo";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Memo memo = new Memo();
            memo.setId(rs.getLong("id"));
            memo.setUsername(rs.getString("username"));
            memo.setContents(rs.getString("contents"));
            return memo;
        });
    }

    public Memo findById(Long id) {
        String sql = "SELECT * FROM memo WHERE id = ?";
        return jdbcTemplate.query(sql, resultSet -> {
            if (resultSet.next()) {
                Memo memo = new Memo();
                memo.setId(resultSet.getLong("id"));
                memo.setUsername(resultSet.getString("username"));
                memo.setContents(resultSet.getString("contents"));
                return memo;
            } else {
                return null;
            }
        }, id);
    }

    public int update(Long id, String username, String contents) {
        String sql = "UPDATE memo SET username = ?, contents = ? WHERE id = ?";
        return jdbcTemplate.update(sql, username, contents, id);
    }

    public int delete(Long id) {
        String sql = "DELETE FROM memo WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
