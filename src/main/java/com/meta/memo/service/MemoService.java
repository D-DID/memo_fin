package com.meta.memo.service;

import com.meta.memo.domain.Memo;
import com.meta.memo.dto.MemoRequestDto;
import com.meta.memo.dto.MemoResponseDto;
import com.meta.memo.repository.MemoRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemoService {
    private final MemoRepository memoRepository;

    public MemoService(MemoRepository memoRepository) {
        this.memoRepository = memoRepository;
    }

    @Transactional
    public MemoResponseDto createMemo(MemoRequestDto memoRequestDto) {
        Memo memo = new Memo(memoRequestDto);
        Memo savedMemo = memoRepository.save(memo);
        MemoResponseDto memoResponseDto = new MemoResponseDto(savedMemo);
        return memoResponseDto;
    }

    @Transactional(readOnly = true)
    public List<MemoResponseDto> getMemos() {
       // List<MemoResponseDto> responseDtoList = memoRepository.findAll()
         //       .stream().map(MemoResponseDto::new).toList();
        List<MemoResponseDto> responseDtoList = memoRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(MemoResponseDto::new).toList();
        return responseDtoList;
    }

    @Transactional(readOnly = true)
    public List<MemoResponseDto> getMemosByKeyword(String keyword) {
        return memoRepository.findByContentsContainingOrderByModifiedAtDesc(keyword)
                .stream().map(MemoResponseDto::new).toList();
    }

    @Transactional
    public Long updateMemo(Long id, MemoRequestDto memoRequestDto) {
        Memo foundMemo = findById(id);
        foundMemo.update(memoRequestDto);
    return id;
    }

    @Transactional
    public Long deleteMemo(Long id) {
        // 해당 id의 메모 가 데이터베이스에 존재하는지 확인
        Memo foundMemo = findById(id);
        memoRepository.delete(foundMemo);
        return id;
    }

    private Memo findById(Long id) {
        return memoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("선택한 id의 메모는 존재하지 않습니다."));
    }
}
