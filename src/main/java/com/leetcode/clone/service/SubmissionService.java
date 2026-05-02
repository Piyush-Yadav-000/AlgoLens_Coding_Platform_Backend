package com.leetcode.clone.service;

import com.leetcode.clone.dto.LeetCodeResponse;
import com.leetcode.clone.dto.TestResult;
import com.leetcode.clone.entity.Problem;
import com.leetcode.clone.entity.Submission;
import com.leetcode.clone.repository.ProblemRepository;
import com.leetcode.clone.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SubmissionService {

    private final ProblemRepository problemRepository;
    private final SubmissionRepository submissionRepository;
    private final JdoodleService jdoodleService;

    public Submission submitCode(Long problemId, String userCode, String language, String userId) throws Exception {
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        String fullCode = createLeetCodeWrapper(problem, userCode, language);
        log.info("Generated code:\n{}", fullCode);

        ExecutionResult result = jdoodleService.executeCode(language, fullCode, "");

        Submission submission = new Submission();
        submission.setUserId(userId);
        submission.setProblemId(problemId);
        submission.setUserCode(userCode);
        submission.setLanguage(language);
        submission.setStatus(determineStatus(result, problem.getSlug()));
        submission.setCpuTime(result.cpuTime);
        submission.setMemory(result.memory);
        submission.setTestResults(result.output);

        return submissionRepository.save(submission);
    }

    public LeetCodeResponse executeAndJudge(Long problemId, String userCode, String language, String userId) {
        try {
            Submission submission = submitCode(problemId, userCode, language, userId);

            LeetCodeResponse result = new LeetCodeResponse();
            result.setStatus(convertStatus(submission.getStatus()));
            result.setRuntime(String.format("%.0f ms", submission.getCpuTime() * 1000));
            result.setMemory(String.format("%.1f MB", submission.getMemory() / 1024.0));
            result.setCodeOutput(submission.getTestResults());
            result.setTestcases(parseLeetCodeTests(submission.getTestResults()));

            return result;
        } catch (Exception e) {
            LeetCodeResponse error = new LeetCodeResponse();
            error.setStatus("Runtime Error");
            error.setCodeOutput(e.getMessage());
            return error;
        }
    }

    private String createLeetCodeWrapper(Problem problem, String userCode, String language) {
        if ("java".equalsIgnoreCase(language)) {
            return createJavaWrapper(problem, userCode);
        }
        return userCode;
    }

    private String createJavaWrapper(Problem problem, String userCode) {
        String slug = problem.getSlug().toLowerCase();
        switch (slug) {
            case "two-sum":
                return createTwoSumWrapper(userCode);
            case "valid-palindrome":
                return createValidPalindromeWrapper(userCode);
            case "contains-duplicate":
                return createContainsDuplicateWrapper(userCode);
            case "best-time-to-buy-and-sell-stock":
            case "best-time-buy-sell-stock":
                return createBestTimeToBuyAndSellStockWrapper(userCode);

            case "valid-parentheses":
                return createValidParenthesesWrapper(userCode);
            case "merge-two-sorted-lists":
                return createMergeTwoSortedListsWrapper(userCode);
            case "climbing-stairs":
                return createClimbingStairsWrapper(userCode);
            case "remove-duplicates-from-sorted-array":
                return createRemoveDuplicatesWrapper(userCode);
            case "first-unique-character-in-a-string":
                return createFirstUniqueCharacterWrapper(userCode);
            case "majority-element":
                return createMajorityElementWrapper(userCode);

            default:
                return createGenericWrapper(userCode);
        }
    }

    private String createTwoSumWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("import java.util.*;\n\n");
        sb.append("public class Solution {\n");
        sb.append("    public int[] twoSum(int[] nums, int target) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "twoSum"))).append("\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        int[] nums1 = {2,7,11,15}; int target1 = 9;\n");
        sb.append("        System.out.println(\"1||[0,1]||\" + java.util.Arrays.toString(sol.twoSum(nums1, target1)));\n");
        sb.append("        int[] nums2 = {3,2,4}; int target2 = 6;\n");
        sb.append("        System.out.println(\"2||[1,2]||\" + java.util.Arrays.toString(sol.twoSum(nums2, target2)));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createValidPalindromeWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("import java.util.*;\n\n");
        sb.append("public class Solution {\n");
        sb.append("    public boolean isPalindrome(String s) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "isPalindrome"))).append("\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        System.out.println(\"1||true||\" + sol.isPalindrome(\"A man, a plan, a canal: Panama\"));\n");
        sb.append("        System.out.println(\"2||false||\" + sol.isPalindrome(\"race a car\"));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createContainsDuplicateWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("import java.util.*;\n\n");
        sb.append("public class Solution {\n");
        sb.append("    public boolean containsDuplicate(int[] nums) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "containsDuplicate"))).append("\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        int[] nums1 = {1,2,3,1};\n");
        sb.append("        System.out.println(\"1||true||\" + sol.containsDuplicate(nums1));\n");
        sb.append("        int[] nums2 = {1,2,3,4};\n");
        sb.append("        System.out.println(\"2||false||\" + sol.containsDuplicate(nums2));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createBestTimeToBuyAndSellStockWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("public class Solution {\n");
        sb.append("    public int maxProfit(int[] prices) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "maxProfit"))).append("\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        int[] prices1 = {7,1,5,3,6,4};\n");
        sb.append("        System.out.println(\"1||5||\" + sol.maxProfit(prices1));\n");
        sb.append("        int[] prices2 = {7,6,4,3,1};\n");
        sb.append("        System.out.println(\"2||0||\" + sol.maxProfit(prices2));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createValidParenthesesWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("import java.util.*;\n\n");
        sb.append("public class Solution {\n");
        sb.append("    public boolean isValid(String s) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "isValid"))).append("\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        System.out.println(\"1||true||\" + sol.isValid(\"()\"));\n");
        sb.append("        System.out.println(\"2||true||\" + sol.isValid(\"()[]{}\"));\n");
        sb.append("        System.out.println(\"3||false||\" + sol.isValid(\"(]\"));\n");
        sb.append("        System.out.println(\"4||false||\" + sol.isValid(\"([)]\"));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createMergeTwoSortedListsWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("import java.util.*;\n\n");
        sb.append("public class Solution {\n");
        sb.append("    static class ListNode {\n");
        sb.append("        int val;\n");
        sb.append("        ListNode next;\n");
        sb.append("        ListNode() {}\n");
        sb.append("        ListNode(int val) { this.val = val; }\n");
        sb.append("        ListNode(int val, ListNode next) { this.val = val; this.next = next; }\n");
        sb.append("    }\n\n");

        sb.append("    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "mergeTwoLists"))).append("\n");
                sb.append("    }\n\n");

        sb.append("    private static ListNode build(int[] arr) {\n");
        sb.append("        ListNode dummy = new ListNode(0);\n");
        sb.append("        ListNode curr = dummy;\n");
        sb.append("        for (int n : arr) {\n");
        sb.append("            curr.next = new ListNode(n);\n");
        sb.append("            curr = curr.next;\n");
        sb.append("        }\n");
        sb.append("        return dummy.next;\n");
        sb.append("    }\n\n");

        sb.append("    private static String stringify(ListNode node) {\n");
        sb.append("        List<Integer> vals = new ArrayList<>();\n");
        sb.append("        while (node != null) {\n");
        sb.append("            vals.add(node.val);\n");
        sb.append("            node = node.next;\n");
        sb.append("        }\n");
        sb.append("        return vals.toString();\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        ListNode a1 = build(new int[]{1,2,4});\n");
        sb.append("        ListNode b1 = build(new int[]{1,3,4});\n");
        sb.append("        System.out.println(\"1||[1, 1, 2, 3, 4, 4]||\" + stringify(sol.mergeTwoLists(a1, b1)));\n");
        sb.append("        ListNode a2 = build(new int[]{});\n");
        sb.append("        ListNode b2 = build(new int[]{});\n");
        sb.append("        System.out.println(\"2||[]||\" + stringify(sol.mergeTwoLists(a2, b2)));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createClimbingStairsWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("public class Solution {\n");
        sb.append("    public int climbStairs(int n) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "climbStairs"))).append("\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        System.out.println(\"1||2||\" + sol.climbStairs(2));\n");
        sb.append("        System.out.println(\"2||3||\" + sol.climbStairs(3));\n");
        sb.append("        System.out.println(\"3||8||\" + sol.climbStairs(5));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createRemoveDuplicatesWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("import java.util.*;\n\n");
        sb.append("public class Solution {\n");
        sb.append("    public int removeDuplicates(int[] nums) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "removeDuplicates"))).append("\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        int[] nums1 = {1,1,2};\n");
        sb.append("        System.out.println(\"1||2||\" + sol.removeDuplicates(nums1));\n");
        sb.append("        int[] nums2 = {0,0,1,1,1,2,2,3,3,4};\n");
        sb.append("        System.out.println(\"2||5||\" + sol.removeDuplicates(nums2));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createFirstUniqueCharacterWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("import java.util.*;\n\n");
        sb.append("public class Solution {\n");
        sb.append("    public int firstUniqChar(String s) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "firstUniqChar"))).append("\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        System.out.println(\"1||0||\" + sol.firstUniqChar(\"leetcode\"));\n");
        sb.append("        System.out.println(\"2||2||\" + sol.firstUniqChar(\"loveleetcode\"));\n");
        sb.append("        System.out.println(\"3||-1||\" + sol.firstUniqChar(\"aabb\"));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createMajorityElementWrapper(String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("import java.util.*;\n\n");
        sb.append("public class Solution {\n");
        sb.append("    public int majorityElement(int[] nums) {\n");
        sb.append(indentBody(extractMethodBody(userCode, "majorityElement"))).append("\n");
        sb.append("    }\n\n");

        sb.append("    public static void main(String[] args) {\n");
        sb.append("        Solution sol = new Solution();\n");
        sb.append("        int[] nums1 = {3,2,3};\n");
        sb.append("        System.out.println(\"1||3||\" + sol.majorityElement(nums1));\n");
        sb.append("        int[] nums2 = {2,2,1,1,1,2,2};\n");
        sb.append("        System.out.println(\"2||2||\" + sol.majorityElement(nums2));\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String createGenericWrapper(String userCode) {
        throw new RuntimeException("Unsupported problem slug for Java wrapper");
    }

    private String extractMethodBody(String userCode, String methodName) {
        String lowerCode = userCode.toLowerCase();
        int methodStart = lowerCode.indexOf(methodName.toLowerCase());
        if (methodStart == -1) {
            return userCode.trim();
        }

        int braceStart = userCode.indexOf("{", methodStart);
        if (braceStart == -1) {
            return userCode.trim();
        }

        int braceCount = 1;
        int bodyEnd = -1;

        for (int i = braceStart + 1; i < userCode.length(); i++) {
            char ch = userCode.charAt(i);
            if (ch == '{') {
                braceCount++;
            } else if (ch == '}') {
                braceCount--;
            }

            if (braceCount == 0) {
                bodyEnd = i;
                break;
            }
        }

        if (bodyEnd == -1) {
            return userCode.substring(braceStart + 1).trim();
        }

        return userCode.substring(braceStart + 1, bodyEnd).trim();
    }

    private String indentBody(String body) {
        if (body == null || body.isBlank()) {
            return "        ";
        }
        return "        " + body.replace("\n", "\n        ");
    }

    private String determineStatus(ExecutionResult result, String slug) {
        if (!"SUCCESS".equalsIgnoreCase(result.status)) {
            String status = result.status == null ? "" : result.status;
            return status.toLowerCase().contains("error") ? "Compilation Error" : status;
        }

        String output = result.output != null ? result.output.trim() : "";
        String slugLower = slug.toLowerCase();

        return switch (slugLower) {
            case "two-sum" -> {
                boolean test1Pass = output.contains("1||[0,1]||[0,1]") || output.contains("1||[0,1]||[0, 1]");
                boolean test2Pass = output.contains("2||[1,2]||[1,2]") || output.contains("2||[1,2]||[1, 2]");
                yield (test1Pass && test2Pass) ? "AC" : "WA";
            }
            case "valid-palindrome" -> {
                boolean test1Pass = output.contains("1||true||true");
                boolean test2Pass = output.contains("2||false||false");
                yield (test1Pass && test2Pass) ? "AC" : "WA";
            }
            case "contains-duplicate" -> {
                boolean test1Pass = output.contains("1||true||true");
                boolean test2Pass = output.contains("2||false||false");
                yield (test1Pass && test2Pass) ? "AC" : "WA";
            }
            case "best-time-to-buy-and-sell-stock", "best-time-buy-sell-stock" -> {
                boolean test1Pass = output.contains("1||5||5");
                boolean test2Pass = output.contains("2||0||0");
                yield (test1Pass && test2Pass) ? "AC" : "WA";
            }
            case "valid-parentheses" -> {
                boolean t1 = output.contains("1||true||true");
                boolean t2 = output.contains("2||true||true");
                boolean t3 = output.contains("3||false||false");
                boolean t4 = output.contains("4||false||false");
                yield (t1 && t2 && t3 && t4) ? "AC" : "WA";
            }
            case "merge-two-sorted-lists" -> {
                boolean t1 = output.contains("1||[1, 1, 2, 3, 4, 4]||[1, 1, 2, 3, 4, 4]");
                boolean t2 = output.contains("2||[]||[]");
                yield (t1 && t2) ? "AC" : "WA";
            }
            case "climbing-stairs" -> {
                boolean t1 = output.contains("1||2||2");
                boolean t2 = output.contains("2||3||3");
                boolean t3 = output.contains("3||8||8");
                yield (t1 && t2 && t3) ? "AC" : "WA";
            }
            case "remove-duplicates-from-sorted-array" -> {
                boolean t1 = output.contains("1||2||2");
                boolean t2 = output.contains("2||5||5");
                yield (t1 && t2) ? "AC" : "WA";
            }
            case "first-unique-character-in-a-string" -> {
                boolean t1 = output.contains("1||0||0");
                boolean t2 = output.contains("2||2||2");
                boolean t3 = output.contains("3||-1||-1");
                yield (t1 && t2 && t3) ? "AC" : "WA";
            }
            case "majority-element" -> {
                boolean t1 = output.contains("1||3||3");
                boolean t2 = output.contains("2||2||2");
                yield (t1 && t2) ? "AC" : "WA";
            }
            default -> "WA";
        };
    }

    private String convertStatus(String status) {
        return switch (status) {
            case "AC" -> "Accepted";
            case "WA" -> "Wrong Answer";
            default -> status;
        };
    }

    private List<TestResult> parseLeetCodeTests(String output) {
        List<TestResult> tests = new ArrayList<>();

        if (output == null || output.isEmpty() || output.contains("error:")) {
            return tests;
        }

        String[] lines = output.split("\n");
        for (String line : lines) {
            if (line.contains("||")) {
                String[] parts = line.split("\\|\\|", 3);
                if (parts.length == 3) {
                    try {
                        TestResult test = new TestResult();
                        test.setTestcase(Integer.parseInt(parts[0].trim()));
                        test.setExpected(parts[1].trim());
                        test.setOutput(parts[2].trim());

                        String expClean = parts[1].replaceAll("[\\[\\] ]", "");
                        String outClean = parts[2].replaceAll("[\\[\\] ]", "");
                        test.setStatus(expClean.equals(outClean) ? "✅ Accepted" : "❌ Wrong Answer");

                        tests.add(test);
                    } catch (Exception ignored) {
                    }
                }
            }
        }

        return tests;
    }
}