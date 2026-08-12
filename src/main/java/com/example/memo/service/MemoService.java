package com.example.memo.service;

import com.example.memo.domain.Memo;
import com.example.memo.dto.MemoRequestDto;
import com.example.memo.dto.MemoResponseDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class MemoService {
    private final JdbcTemplate jdbcTemplate;

    public MemoService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public MemoResponseDto createMemo(MemoRequestDto memoRequestDto) {
        // RequestDto -> Entity 변환
        Memo memo = new Memo(memoRequestDto);
        // DB가 생성한 id를 Entity에 반영
        memo.setId(keyHolder.getKey().longValue());

        // Entity -> ResponseDto 변환
        return new MemoResponseDto(memo);
    }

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

    public Long updateMemo(Long id, MemoRequestDto memoRequestDto) {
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

    public Long deleteMemo(Long id) {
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

    // 해당 id의 메모가 데이터베이스에 존재하는지 확인하는 헬퍼 메서드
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
