package com.gusmurphy.fun.aoc.year2026.day1;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

public class CommonIds {
    public static List<Integer> topThreeMostCommon(List<Integer> ids) {
        return ids.stream().collect(new MostCommonIdCollector());
    }

    public static List<Integer> topThreeLeastCommon(List<Integer> ids) {
        return ids.stream().collect(new LeastCommonIdCollector());
    }

    private static class MostCommonIdCollector implements Collector<Integer, HashMap<Integer, Integer>, List<Integer>> {
        @Override
        public Supplier<HashMap<Integer, Integer>> supplier() {
            return HashMap::new;
        }

        @Override
        public BiConsumer<HashMap<Integer, Integer>, Integer> accumulator() {
            return (map, next) -> map.compute(next, (k, current) -> {
                if (current == null) {
                    return 1;
                }
                return current + 1;
            });
        }

        @Override
        public BinaryOperator<HashMap<Integer, Integer>> combiner() {
            return (left, right) -> {
                left.putAll(right);
                return left;
            };
        }

        @Override
        public Function<HashMap<Integer, Integer>, List<Integer>> finisher() {
            return map -> map
                    .entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                    .limit(3)
                    .map(Map.Entry::getKey)
                    .toList();
        }

        @Override
        public Set<Characteristics> characteristics() {
            return Set.of();
        }
    }

    private static class LeastCommonIdCollector implements Collector<Integer, HashMap<Integer, Integer>, List<Integer>> {
        @Override
        public Supplier<HashMap<Integer, Integer>> supplier() {
            return HashMap::new;
        }

        @Override
        public BiConsumer<HashMap<Integer, Integer>, Integer> accumulator() {
            return (map, next) -> map.compute(next, (k, current) -> {
                if (current == null) {
                    return 1;
                }
                return current + 1;
            });
        }

        @Override
        public BinaryOperator<HashMap<Integer, Integer>> combiner() {
            return (left, right) -> {
                left.putAll(right);
                return left;
            };
        }

        @Override
        public Function<HashMap<Integer, Integer>, List<Integer>> finisher() {
            return map -> map
                    .entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByValue())
                    .limit(3)
                    .map(Map.Entry::getKey)
                    .toList();
        }

        @Override
        public Set<Characteristics> characteristics() {
            return Set.of();
        }
    }
}
