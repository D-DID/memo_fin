package com.example.memo.controller;

import com.example.memo.domain.Memo;
import com.example.memo.dto.MemoRequestDto;
import com.example.memo.dto.MemoResponseDto;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/memos")
public class MemoController {

    // 임시 데이터베이스 (HashMap 활용)
    private final Map<Long, Memo> memoList = new HashMap<>();

    @PostMapping
    public MemoResponseDto createMemo(@RequestBody MemoRequestDto memoRequestDto) {

        // RequestDto -> Entity 변환
        Memo memo = new Memo(memoRequestDto);

        // 현재 저장된 Memo들의 최대 id 체크
        Long maxId = memoList.size() > 0
                ? Collections.max(memoList.keySet()) + 1
                : 1;

        memo.setId(maxId);

        // DB 저장
        memoList.put(memo.getId(), memo);

        // Entity -> ResponseDto 변환
        MemoResponseDto memoResponseDto = new MemoResponseDto(memo);

        return memoResponseDto;
    }

    @GetMapping
    public List<MemoResponseDto> getMemos() {

        // Map -> List
        return memoList.values()
                .stream()
                .map(MemoResponseDto::new)
                .toList();
    }

    @PutMapping("{id}")
    public Long updateMemo(
            @PathVariable Long id,
            @RequestBody MemoRequestDto memoRequestDto) {

        // 해당 id의 메모가 DB에 존재하는지 확인
        if (memoList.containsKey(id)) {

            // 해당 메모 가져오기
            Memo memo = memoList.get(id);

            // 메모 수정
            memo.update(memoRequestDto);

            return memo.getId();

        } else {
            throw new IllegalArgumentException(
                    "선택한 id의 메모는 존재하지 않습니다."
            );
        }
    }
/*수정 update 26.08.12*/
    @DeleteMapping("{id}")
    public Long deleteMemo(@PathVariable Long id) {

        // 해당 id의 메모가 DB에 존재하는지 확인
        if (memoList.containsKey(id)) {

            // 메모 삭제
            Memo memo = memoList.remove(id);

            return memo.getId();

        } else {
            throw new IllegalArgumentException(
                    "선택한 id의 메모는 존재하지 않습니다."
            );
        }
    }
}