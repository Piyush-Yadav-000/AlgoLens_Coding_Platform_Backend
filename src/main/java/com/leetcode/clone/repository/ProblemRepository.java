package com.leetcode.clone.repository;

import com.leetcode.clone.entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {
    List<Problem> findByDifficulty(String difficulty);
    List<Problem> findByTopic(String topic);
    List<Problem> findByDifficultyAndTopic(String difficulty, String topic);

    Optional<Problem> findBySlug(String slug);

    List<Problem> findByDifficultyIgnoreCase(String difficulty);

    List<Problem> findByTopicIgnoreCase(String topic);

    // For UserService
    @Query("SELECT p.title FROM Problem p WHERE p.id = :id")
    String findTitleById(@Param("id") Long id);

}
