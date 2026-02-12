package task3;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Pipeline {

    public static int process(List<String> input) {

        Function<String, String> trim = String::trim;
        Predicate<String> notEmpty = s -> !s.isEmpty();

        Function<String, Optional<Integer>> parse = s -> {
            try {
                return Optional.of(Integer.parseInt(s));
            } catch (Exception e) {
                return Optional.empty();
            }
        };

        Predicate<Integer> even = n -> n % 2 == 0;

        return input.stream()
                .map(trim)
                .filter(notEmpty)
                .map(parse)
                .flatMap(Optional::stream)
                .filter(even)
                .mapToInt(Integer::intValue)
                .sum();
    }
}

