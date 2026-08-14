package com.meta.memo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.meta.memo.domain.Memo;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class MemoResponseDto {
    private Long id; // 요즘은 id를 많이 쓰지 않지만 공식문서에서는 쓰고 있음
    private String username; // 이것이 우리가 흔히 쓰는 id
    private String contents;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDateTime modifiedAt;

    public MemoResponseDto(Memo memo) {
        this.id = memo.getId();
        this.username = memo.getUsername();
        this.contents = memo.getContents();
        this.modifiedAt= memo.getModifiedAt();
    }

}
