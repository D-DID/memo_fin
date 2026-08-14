package com.meta.memo.domain;

import com.meta.common.domain.TimeStamped;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import com.meta.memo.dto.MemoRequestDto;

@Getter
@Setter
@NoArgsConstructor
@Table(name="memo")
@Entity
public class Memo extends TimeStamped {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 요즘은 id를 많이 쓰지 않지만 공식문서에서는 쓰고 있음

    @Column(name = "username",nullable = false)
    private String username; // 이것이 우리가 흔히 쓰는 id

    @Column(name = "contents", nullable = false, length = 500)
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
