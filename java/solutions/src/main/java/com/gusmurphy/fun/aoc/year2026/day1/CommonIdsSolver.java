package com.gusmurphy.fun.aoc.year2026.day1;

import com.gusmurphy.fun.aoc.helper.LineReader;

public class CommonIdsSolver {
    public static Integer solveFromFileForMostCommon(String path) {
        var idsFromFile = LineReader.readAllLinesFrom(path)
                .map(Integer::parseInt)
                .toList();

        return CommonIds.topThreeMostCommon(idsFromFile)
                .stream()
                .reduce((a, b) -> a * b)
                .orElseThrow();
    }

    public static Integer solveFromFileForLeastCommon(String path) {
        var idsFromFile = LineReader.readAllLinesFrom(path)
                .map(Integer::parseInt)
                .toList();

        return CommonIds.topThreeLeastCommon(idsFromFile)
                .stream()
                .reduce((a, b) -> a * b)
                .orElseThrow();
    }
}
