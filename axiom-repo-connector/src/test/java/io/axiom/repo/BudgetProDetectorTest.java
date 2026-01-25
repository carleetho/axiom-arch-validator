package io.axiom.repo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class BudgetProDetectorTest {

    @TempDir
    Path tempDir;

    private final BudgetProDetector detector = new BudgetProDetector();

    @Test
    void shouldDetectBudgetProRepositoryWithRoadmap() throws IOException {
        Files.createFile(tempDir.resolve("BudgetPro.roadmap.json"));
        assertTrue(detector.isBudgetProRepository(tempDir));
    }

    @Test
    void shouldDetectBudgetProRepositoryWithAxiomDir() throws IOException {
        Files.createDirectory(tempDir.resolve(".axiom"));
        assertTrue(detector.isBudgetProRepository(tempDir));
    }

    @Test
    void shouldNotDetectNonBudgetProRepository() {
        assertFalse(detector.isBudgetProRepository(tempDir));
    }
}
