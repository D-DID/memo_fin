package com.example.memo.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import com.example.memo.dto.MemoRequestDto;

@Getter
@Setter
@NoArgsConstructor
public class Memo {
    private Long id; // 요즘은 id를 많이 쓰지 않지만 공식문서에서는 쓰고 있음
    private String username; // 이것이 우리가 흔히 쓰는 id
    private String contents;

    public Memo(MemoRequestDto memoRequestDto) {
        this.username = memoRequestDto.getUsername();
        this.contents = memoRequestDto.getContents();
    }

    public void update(MemoRequestDto memoRequestDto) {
        this.username = memoRequestDto.getUsername();
        this.contents = memoRequestDto.getContents();
    }
}
