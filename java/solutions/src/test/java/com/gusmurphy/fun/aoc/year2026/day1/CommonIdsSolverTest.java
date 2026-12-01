package com.gusmurphy.fun.aoc.year2026.day1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CommonIdsSolverTest {

    @Test
    void exampleInput() {
        var solution = CommonIdsSolver.solveFromFileForMostCommon("src/test/resources/year2026/day1/id-list-example.txt");
        Assertions.assertEquals(186276, solution);
    }

    @Test
    void actualPart1Input() {
        var solution = CommonIdsSolver.solveFromFileForMostCommon("src/main/resources/input/year2026/day1.txt");
        Assertions.assertEquals(43206436, solution);
    }

    @Test
    void examplePart2Input() {
        var solution = CommonIdsSolver.solveFromFileForLeastCommon("src/test/resources/year2026/day1/id-list-example.txt");
        Assertions.assertEquals(193050, solution);
    }

    @Test
    void actualPart2Input() {
        var solution = CommonIdsSolver.solveFromFileForLeastCommon("src/main/resources/input/year2026/day1.txt");
        Assertions.assertEquals(69086280, solution);
    }
}
