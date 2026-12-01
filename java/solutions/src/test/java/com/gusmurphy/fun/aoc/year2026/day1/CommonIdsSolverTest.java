package com.gusmurphy.fun.aoc.year2026.day1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CommonIdsSolverTest {

    @Test
    void exampleInput() {
        var solution = CommonIdsSolver.solveFromFile("src/test/resources/year2026/day1/id-list-example.txt");
        Assertions.assertEquals(186276, solution);
    }
}
