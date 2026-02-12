import task1.Parser;
import task3.Pipeline;
import task4.TemplateEngine;
import task5.*;
import task10.FileProcessor;

import java.math.BigDecimal;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("Task1:");
        System.out.println(Parser.parse("123"));
        System.out.println(Parser.parse("true"));
        System.out.println(Parser.parse("2024-01-01"));

        System.out.println("\nTask3:");
        List<String> data = List.of(" 1 ", "2", "", "4", "7", "8");
        System.out.println(Pipeline.process(data));

        System.out.println("\nTask4:");
        Map<String, Object> map = new HashMap<>();
        map.put("name", "Aigerim");
        map.put("balance", 1234.5);
        System.out.println(
                TemplateEngine.render(
                        "Hello ${name}, balance=${balance:0.00}", map));

        System.out.println("\nTask5:");
        Money m1 = new Money(new BigDecimal("10.5"));
        OrderItem item = new OrderItem("Book", m1, 2);
        Order order = new Order(List.of(item));
        System.out.println(order.total());

        System.out.println("\nTask10:");
        System.out.println(
                FileProcessor.countErrors(
                        "/Users/aigerimkaiyrzhanova3/Documents/hello/java-tasks2/src/test.txt"
                )
        );
    }
}
