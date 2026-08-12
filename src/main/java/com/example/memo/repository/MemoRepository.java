package com.example.memo.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import java.sql.PreparedStatement;
import java.sql.Statement;

public class MemoRepository {
    private final JdbcTemplate jdbcTemplate;

    public MemoRepository (JdbcTemplate jdbcTemplate){
        private final JdbcTemplate jdbcTemplate;
public MemoRepository(JdbcTemplate jdbcTemplate){
            this.jdbcTemplate = jdbcTemplate;}}
public Memosave(Memo memo){
    // DB 저장
    KeyHolder keyHolder = new GeneratedKeyHolder(); //기본키를 반환 받기 위한 객체
    String sql = "INSERT INTO memo(username,contents) VALUES(?,?)";
    jdbcTemplate.update(con -> {
        PreparedStatement preparedStatement = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        preparedStatement.setString(1, memo.getUsername());
        preparedStatement.setString(2, memo.getContents());
        return preparedStatement;
    }, keyHolder);



}

}
