package task1;

import java.time.LocalDate;
import java.util.function.Function;

public enum DataType {

    INT(Integer::parseInt),
    DOUBLE(Double::parseDouble),
    BOOLEAN(Boolean::parseBoolean),
    DATE(LocalDate::parse),
    STRING(s -> s);

    private final Function<String, ?> parser;

    DataType(Function<String, ?> parser) {
        this.parser = parser;
    }

    public Object tryParse(String input) {
        try {
            return parser.apply(input);
        } catch (Exception e) {
            return null;
        }
    }
}

