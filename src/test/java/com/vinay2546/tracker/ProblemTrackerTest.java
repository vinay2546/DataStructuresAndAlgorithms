package com.vinay2546.tracker;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProblemTrackerTest {
    @TempDir
    Path root;

    @Test
    void repeatedBuildsDoNotNestAdditionalNotesAndPreserveExistingInformation() throws Exception {
        Path readme = root.resolve("src/main/java/Array/A_Fundamentals/AA_TwoSum_LT1/README.md");
        Files.createDirectories(readme.getParent());
        Files.writeString(readme, """
                # Two Sum — 1

                **Status:** Solved

                ## Problem

                Find two values that sum to the target.

                ## Additional Notes

                ### Additional Notes

                ### Additional Notes

                ### Interview Tip

                Keep the original indices.

                ## Edge Cases

                Negative numbers are allowed.
                """, StandardCharsets.UTF_8);

        ProblemTracker.main(new String[]{root.toString()});
        String first = Files.readString(readme);
        ProblemTracker.main(new String[]{root.toString()});
        String second = Files.readString(readme);
        ProblemTracker.main(new String[]{root.toString()});
        String third = Files.readString(readme);

        assertEquals(first, second, "Second build must not rewrite the problem README");
        assertEquals(second, third, "Third build must remain stable");
        assertEquals(1, first.split("## Additional Notes", -1).length - 1);
        assertFalse(first.contains("### Additional Notes"));
        assertTrue(first.contains("### Interview Tip\n\nKeep the original indices."));
        assertTrue(first.contains("### Edge Cases\n\nNegative numbers are allowed."));
        assertTrue(first.contains("**Status:** Solved"));
    }

    @Test
    void standaloneCustomSectionIsNormalizedOnlyOnce() throws Exception {
        Path readme = root.resolve("src/main/java/Array/A_Fundamentals/AB_ContainsDuplicate_LT217/README.md");
        Files.createDirectories(readme.getParent());
        Files.writeString(readme, """
                # Contains Duplicate — 217

                **Status:** Not Started

                ## Implementation Notes

                HashSet is an option.
                """, StandardCharsets.UTF_8);

        ProblemTracker.main(new String[]{root.toString()});
        String first = Files.readString(readme);
        ProblemTracker.main(new String[]{root.toString()});
        assertEquals(first, Files.readString(readme));
        assertTrue(first.contains("## Additional Notes\n\n### Implementation Notes\n\nHashSet is an option."));
    }
}
