package com.example.memo.dto;

import com.example.memo.domain.Memo;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MemoResponseDto {
    private Long id; // 요즘은 id를 많이 쓰지 않지만 공식문서에서는 쓰고 있음
    private String username; // 이것이 우리가 흔히 쓰는 id
    private String contents;

    public MemoResponseDto(Memo memo) {
        this.id = memo.getId();
        this.username = memo.getUsername();
        this.contents = memo.getContents();
    }

}
