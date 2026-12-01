package com.gusmurphy.fun.aoc.year2026.day1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CommonIdsTest {

    @Test
    void findsTheThreeMostCommonIds() {
        var ids = List.of(1, 1, 2, 2, 3, 3, 4);
        var result = CommonIds.topThreeMostCommon(ids);
        Assertions.assertEquals(List.of(1, 2, 3), result);
    }

    @Test
    void findsTheLeastMostCommonIds() {
        var ids = List.of(1, 1, 2, 2, 3, 3, 4, 5, 6);
        var result = CommonIds.topThreeLeastCommon(ids);
        Assertions.assertEquals(List.of(4, 5, 6), result);
    }
}
