package task7;

import java.time.LocalDateTime;

public record Event(
        long userId,
        EventType type,
        LocalDateTime timestamp
) {}
