package com.leetcode.clone.repository;

import com.leetcode.clone.entity.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestCaseRepository extends JpaRepository<TestCase, Long> {

    // ✅ Basic queries
    List<TestCase> findByProblemId(Long problemId);

    // ✅ FIXED: Use @Query for Boolean + Long combo
    @Query("SELECT t FROM TestCase t WHERE t.problemId = :problemId AND t.isPublic = true")
    List<TestCase> findByProblemIdAndIsPublicTrue(@Param("problemId") Long problemId);

    // ✅ Count queries
    @Query("SELECT COUNT(t) FROM TestCase t WHERE t.problemId = :problemId")
    long countByProblemId(@Param("problemId") Long problemId);

    @Query("SELECT COUNT(t) FROM TestCase t WHERE t.problemId = :problemId AND t.isPublic = true")
    long countByProblemIdAndIsPublicTrue(@Param("problemId") Long problemId);
}
