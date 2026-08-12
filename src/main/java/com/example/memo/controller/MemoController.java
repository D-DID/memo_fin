package com.example.memo.controller;

import com.example.memo.domain.Memo;
import com.example.memo.dto.MemoRequestDto;
import com.example.memo.dto.MemoResponseDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.web.bind.annotation.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@RestController
@RequestMapping("api/memos")
public class MemoController {
    private JdbcTemplate jdbcTemplate;

    public MemoController(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostMapping
    public MemoResponseDto createMemo(@RequestBody MemoRequestDto memoRequestDto) {
        // RequestDto -> Entity 변환
        Memo memo = new Memo(memoRequestDto);

        // DB 저장
        KeyHolder keyHolder = new GeneratedKeyHolder(); //기본키를 반환 받기 위한 객체
        String sql ="INSERT INTO memo(username,contents) VALUES(?,?)";
        jdbcTemplate.update(con->{
            PreparedStatement preparedStatement = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1,memo.getUsername());
            preparedStatement.setString(2,memo.getContents());
            return preparedStatement;
        },keyHolder);

        // DB가 생성한 id를 Entity에 반영
        memo.setId(keyHolder.getKey().longValue());

        // Entity -> ResponseDto 변환
        MemoResponseDto memoResponseDto = new MemoResponseDto(memo);
        return memoResponseDto;
    }

    @GetMapping
    public List<MemoResponseDto> getMemos() {

        // DB 조회
        String sql = "SELECT * FROM memo";

        List<MemoResponseDto> responseDtoList = jdbcTemplate.query(sql, new RowMapper<MemoResponseDto>() {
            @Override
            public MemoResponseDto mapRow(ResultSet rs, int rowNum) throws SQLException {
                Long id = rs.getLong("id");
                String username = rs.getString("username");
                String contents = rs.getString("contents");
                return new MemoResponseDto(id, username, contents);
            }
        });

        return responseDtoList;
    }

    @PutMapping("{id}")
    public Long updateMemo(
            @PathVariable Long id,
            @RequestBody MemoRequestDto memoRequestDto) {

        // 해당 id의 메모가 DB에 존재하는지 확인
        Memo foundMemo = findById(id);
        if (foundMemo == null) {
            throw new IllegalArgumentException("선택한 id의 메모는 존재하지 않습니다.");
        }

        // 메모 내용 수정
        String sql = "UPDATE memo SET username = ?, contents = ? WHERE id = ?";
        jdbcTemplate.update(sql, memoRequestDto.getUsername(), memoRequestDto.getContents(), id);

        return id;
    }

    @DeleteMapping("{id}")
    public Long deleteMemo(@PathVariable Long id) {

        // 해당 id의 메모 삭제
        String sql = "DELETE FROM memo WHERE id = ?";
        int deletedRow = jdbcTemplate.update(sql, id);

        // 삭제된 row가 없으면 해당 id의 메모가 존재하지 않는 것
        if (deletedRow == 0) {
            throw new IllegalArgumentException(
                    "선택한 id의 메모는 존재하지 않습니다."
            );
        }

        return id;
    }


    private Memo findById(Long id) {
        // DB 조회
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
}