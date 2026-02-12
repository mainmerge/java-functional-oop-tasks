    package task4;

    import java.util.Map;
    import java.util.regex.*;
    import java.text.DecimalFormat;

    public class TemplateEngine {

        private static final Pattern PATTERN =
                Pattern.compile("\\$\\{(\\w+)(?::([^}]+))?}");

        public static String render(String template, Map<String, Object> data) {

            Matcher m = PATTERN.matcher(template);
            StringBuffer result = new StringBuffer();

            while (m.find()) {
                String key = m.group(1);
                String format = m.group(2);

                Object value = data.getOrDefault(key, "");

                if (format != null && value instanceof Number) {
                    value = new DecimalFormat(format).format(value);
                }

                m.appendReplacement(result, value.toString());
            }

            m.appendTail(result);
            return result.toString();
        }
    }

