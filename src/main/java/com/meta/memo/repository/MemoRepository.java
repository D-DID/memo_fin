package com.meta.memo.repository;

import com.meta.memo.domain.Memo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemoRepository extends JpaRepository<Memo, Long> {
    List<Memo> findAllByOrderByCreatedAtDesc();

    // contents에 keyword가 포함된 메모를, 수정시간 기준 내림차순으로 조회
    List<Memo> findByContentsContainingOrderByModifiedAtDesc(String keyword);
}
