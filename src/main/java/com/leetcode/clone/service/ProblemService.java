//package com.leetcode.clone.service;
//
//import com.leetcode.clone.dto.ProblemDetailResponse;
//import com.leetcode.clone.dto.ProblemResponse;
//import com.leetcode.clone.entity.Problem;
//import com.leetcode.clone.repository.ProblemRepository;
//import com.leetcode.clone.repository.TestCaseRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class ProblemService {
//    // ✅ SINGLE repository injection
//    private final ProblemRepository problemRepository;
//    private final TestCaseRepository testCaseRepository;
//
//    public List<ProblemResponse> getAllProblems(String difficulty, String topic) {
//        List<Problem> problems = problemRepository.findAll();
//
//        if (difficulty != null && !difficulty.isEmpty()) {
//            problems = problems.stream()
//                    .filter(p -> p.getDifficulty().equalsIgnoreCase(difficulty))
//                    .collect(Collectors.toList());
//        }
//
//        if (topic != null && !topic.isEmpty()) {
//            problems = problems.stream()
//                    .filter(p -> p.getTopic().equalsIgnoreCase(topic))
//                    .collect(Collectors.toList());
//        }
//
//        return problems.stream()
//                .map(this::toProblemResponse)
//                .collect(Collectors.toList());
//    }
//
//    // ✅ FIXED: SINGLE method with test case counts
//    public ProblemDetailResponse getProblemDetailById(Long id) {
//        Problem problem = problemRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Problem with ID " + id + " not found"));
//
//        long totalTestCases = testCaseRepository.countByProblemId(id);
//        long publicTestCases = testCaseRepository.countByProblemIdAndIsPublicTrue(id);
//
//        return ProblemDetailResponse.builder()
//                .id(problem.getId())
//                .title(problem.getTitle())
//                .slug(problem.getSlug())
//                .difficulty(problem.getDifficulty())
//                .description(problem.getDescription())
//                .functionSignature(problem.getFunctionSignature())
//                .starterCode(problem.getStarterCode())  // ✅ LEETCODE TEMPLATE
//                .testCasesJson(problem.getTestCasesJson())
//                .totalTestCases(totalTestCases)
//                .publicTestCases(publicTestCases)
//                .acceptanceRate(problem.getAcceptanceRate())
//                .build();
//    }
//
//
//    public ProblemDetailResponse getProblemDetailBySlug(String slug) {
//        Problem problem = problemRepository.findBySlug(slug)
//                .orElseThrow(() -> new RuntimeException("Problem with slug '" + slug + "' not found"));
//        return toProblemDetailResponse(problem);
//    }
//
//    public List<ProblemResponse> getProblemsByDifficulty(String difficulty) {
//        return problemRepository.findByDifficultyIgnoreCase(difficulty)
//                .stream()
//                .map(this::toProblemResponse)
//                .collect(Collectors.toList());
//    }
//
//    public List<ProblemResponse> getProblemsByTopic(String topic) {
//        return problemRepository.findByTopicIgnoreCase(topic)
//                .stream()
//                .map(this::toProblemResponse)
//                .collect(Collectors.toList());
//    }
//
//    private ProblemResponse toProblemResponse(Problem problem) {
//        return ProblemResponse.builder()
//                .id(problem.getId())
//                .title(problem.getTitle())
//                .slug(problem.getSlug())
//                .difficulty(problem.getDifficulty())
//                .topic(problem.getTopic())
//                .build();
//    }
//
//    // ✅ Helper method - WITHOUT test case counts (for slug lookup)
//    // ✅ FIX THIS METHOD in ProblemService.java
//    private ProblemDetailResponse toProblemDetailResponse(Problem problem) {
//        long totalTestCases = testCaseRepository.countByProblemId(problem.getId());
//        long publicTestCases = testCaseRepository.countByProblemIdAndIsPublicTrue(problem.getId());
//
//        return ProblemDetailResponse.builder()
//                .id(problem.getId())
//                .title(problem.getTitle())
//                .slug(problem.getSlug())
//                .difficulty(problem.getDifficulty())
//                .description(problem.getDescription())
//                .functionSignature(problem.getFunctionSignature())
//                .starterCode(problem.getStarterCode())  // ✅ ADD THIS LINE
//                .testCasesJson(problem.getTestCasesJson())
//                .totalTestCases(totalTestCases)        // ✅ ADD THESE
//                .publicTestCases(publicTestCases)      // ✅ COMPLETE COUNTS
//                .acceptanceRate(problem.getAcceptanceRate())
//                .build();
//    }
//
//}



package com.leetcode.clone.service;

import com.leetcode.clone.dto.ProblemDetailResponse;
import com.leetcode.clone.dto.ProblemResponse;
import com.leetcode.clone.entity.Problem;
import com.leetcode.clone.repository.ProblemRepository;
import com.leetcode.clone.repository.TestCaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProblemService {

    private final ProblemRepository problemRepository;
    private final TestCaseRepository testCaseRepository;

    public List<ProblemResponse> getAllProblems(String difficulty, String topic) {
        List<Problem> problems = problemRepository.findAll();

        if (difficulty != null && !difficulty.isEmpty()) {
            problems = problems.stream()
                    .filter(p -> p.getDifficulty() != null && p.getDifficulty().equalsIgnoreCase(difficulty))
                    .collect(Collectors.toList());
        }

        if (topic != null && !topic.isEmpty()) {
            problems = problems.stream()
                    .filter(p -> p.getTopic() != null && p.getTopic().equalsIgnoreCase(topic))
                    .collect(Collectors.toList());
        }

        return problems.stream()
                .map(this::toProblemResponse)
                .collect(Collectors.toList());
    }

    public ProblemDetailResponse getProblemDetailById(Long id) {
        Problem problem = problemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Problem with ID " + id + " not found"));

        return toProblemDetailResponse(problem);
    }

    public ProblemDetailResponse getProblemDetailBySlug(String slug) {
        Problem problem = problemRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Problem with slug '" + slug + "' not found"));
        return toProblemDetailResponse(problem);
    }

    public List<ProblemResponse> getProblemsByDifficulty(String difficulty) {
        return problemRepository.findByDifficultyIgnoreCase(difficulty)
                .stream()
                .map(this::toProblemResponse)
                .collect(Collectors.toList());
    }

    public List<ProblemResponse> getProblemsByTopic(String topic) {
        return problemRepository.findByTopicIgnoreCase(topic)
                .stream()
                .map(this::toProblemResponse)
                .collect(Collectors.toList());
    }

    private ProblemResponse toProblemResponse(Problem problem) {
        return ProblemResponse.builder()
                .id(problem.getId())
                .title(problem.getTitle())
                .slug(problem.getSlug())
                .difficulty(problem.getDifficulty())
                .topic(problem.getTopic())
                .build();
    }

    private ProblemDetailResponse toProblemDetailResponse(Problem problem) {
        long totalTestCases = testCaseRepository.countByProblemId(problem.getId());
        long publicTestCases = testCaseRepository.countByProblemIdAndIsPublicTrue(problem.getId());

        return ProblemDetailResponse.builder()
                .id(problem.getId())
                .title(problem.getTitle())
                .slug(problem.getSlug())
                .difficulty(problem.getDifficulty())
                .description(problem.getDescription())
                .functionSignature(problem.getFunctionSignature())
                .starterCode(problem.getStarterCode())
                .testCasesJson(problem.getTestCasesJson())
                .totalTestCases(totalTestCases)
                .publicTestCases(publicTestCases)
                .acceptanceRate(problem.getAcceptanceRate())
                .examplesJson(problem.getExamplesJson())
                .constraints(problem.getConstraints())
                .build();
    }
}
