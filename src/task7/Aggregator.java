package task7;

import java.util.*;
import java.util.stream.*;

public class Aggregator {

    public static Map<Long, Map<EventType, List<Event>>> aggregate(List<Event> events) {

        return events.stream()
                .sorted(Comparator.comparing(Event::timestamp))
                .reduce(
                        new HashMap<>(),
                        (map, e) -> {
                            map.computeIfAbsent(e.userId(), k -> new HashMap<>())
                                    .computeIfAbsent(e.type(), k -> new ArrayList<>())
                                    .add(e);
                            return map;
                        },
                        (m1, m2) -> { m1.putAll(m2); return m1; }
                );
    }
}

