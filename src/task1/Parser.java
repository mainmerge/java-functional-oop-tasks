package task1;

public class Parser {

    public static Object parse(String input) {
        for (DataType type : DataType.values()) {
            Object value = type.tryParse(input);
            if (value != null) return value;
        }
        return input;
    }
}

