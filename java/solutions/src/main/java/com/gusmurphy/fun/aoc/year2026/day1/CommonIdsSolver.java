package com.gusmurphy.fun.aoc.year2026.day1;

import com.gusmurphy.fun.aoc.helper.LineReader;

public class CommonIdsSolver {
    public static Integer solveFromFile(String path) {
        var idsFromFile = LineReader.readAllLinesFrom(path)
                .map(Integer::parseInt)
                .toList();

        return CommonIds.topThree(idsFromFile)
                .stream()
                .reduce((a, b) -> a * b)
                .orElseThrow();
    }
}
