package com.example.memo.service;

import com.example.memo.domain.Memo;
import com.example.memo.dto.MemoRequestDto;
import com.example.memo.dto.MemoResponseDto;
import com.example.memo.repository.MemoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemoService {
    private final MemoRepository memoRepository;

    public MemoService(MemoRepository memoRepository) {
        this.memoRepository = memoRepository;
    }

    public MemoResponseDto createMemo(MemoRequestDto memoRequestDto) {
        // RequestDto -> Entity 변환
        Memo memo = new Memo(memoRequestDto);

        Memo savedMemo = memoRepository.save(memo);

        // Entity -> ResponseDto 변환
        return new MemoResponseDto(savedMemo);
    }

    public List<MemoResponseDto> getMemos() {
        return memoRepository.findAll()
                .stream()
                .map(MemoResponseDto::new)
                .toList();
    }

    public Long updateMemo(Long id, MemoRequestDto memoRequestDto) {
        // 해당 id의 메모가 DB에 존재하는지 확인
        Memo foundMemo = memoRepository.findById(id);
        if (foundMemo == null) {
            throw new IllegalArgumentException("선택한 id의 메모는 존재하지 않습니다.");
        }

        // 메모 내용 수정
        memoRepository.update(id, memoRequestDto.getUsername(), memoRequestDto.getContents());

        return id;
    }

    public Long deleteMemo(Long id) {
        // 해당 id의 메모 삭제
        int deletedRow = memoRepository.delete(id);

        // 삭제된 row가 없으면 해당 id의 메모가 존재하지 않는 것
        if (deletedRow == 0) {
            throw new IllegalArgumentException("선택한 id의 메모는 존재하지 않습니다.");
        }

        return id;
    }
}
