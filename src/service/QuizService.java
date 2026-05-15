package service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import model.Question;

public class QuizService {

    public static List<Question> fetchQuestions(int amount, int categoryId) {

    // Computers and Maths = only hardcoded
    if (categoryId == 18 || categoryId == 19) {
        return getHardcodedQuestions(categoryId);
    }

    // Sports and GK = API
    List<Question> questions = new ArrayList<>();

    try {
        String category = mapCategory(categoryId);

        String apiUrl = "https://the-trivia-api.com/v2/questions?limit=" + amount
                + "&categories=" + category
                + "&difficulties=medium";

        HttpURLConnection con = (HttpURLConnection) new URL(apiUrl).openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("User-Agent", "Mozilla/5.0");
        con.setConnectTimeout(8000);
        con.setReadTimeout(8000);

        int status = con.getResponseCode();

        if (status != 200) {
            System.out.println("Trivia API error: " + status);
            return questions;
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            response.append(line);
        }

        br.close();

        String json = response.toString();

        Pattern objectPattern = Pattern.compile("\\{\\s*\"category\".*?\\}(?=\\s*,\\s*\\{|\\s*\\])", Pattern.DOTALL);
        Matcher objectMatcher = objectPattern.matcher(json);

        while (objectMatcher.find()) {
            String item = objectMatcher.group();

            String questionText = extractQuestionText(item);
            String correctAnswer = extractJsonString(item, "correctAnswer");
            List<String> incorrectAnswers = extractJsonArray(item, "incorrectAnswers");

            if (questionText.isEmpty() || correctAnswer.isEmpty() || incorrectAnswers.size() < 3) {
                continue;
            }

            List<String> options = new ArrayList<>();
            options.add(decodeHtml(correctAnswer));

            for (String wrong : incorrectAnswers) {
                options.add(decodeHtml(wrong));
            }

            Collections.shuffle(options);

            questions.add(new Question(
                    decodeHtml(questionText),
                    options,
                    decodeHtml(correctAnswer)
            ));
        }

    } catch (Exception e) {
        System.out.println("Failed to fetch questions: " + e.getMessage());
    }

    if (!questions.isEmpty()) {
    return questions;
}

System.out.println("Using hardcoded questions...");
return getHardcodedQuestions(categoryId);
}

    private static String mapCategory(int categoryId) {
        switch (categoryId) {
            case 18:
                return "science";
            case 19:
                return "science";
            case 21:
                return "sport_and_leisure";
            case 9:
            default:
                return "general_knowledge";
        }
    }

    private static String extractQuestionText(String item) {
        Pattern p = Pattern.compile("\"question\"\\s*:\\s*\\{\\s*\"text\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"");
        Matcher m = p.matcher(item);

        if (m.find()) {
            return cleanJsonString(m.group(1));
        }

        return "";
    }

    private static String extractJsonString(String source, String key) {
        Pattern p = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"");
        Matcher m = p.matcher(source);

        if (m.find()) {
            return cleanJsonString(m.group(1));
        }

        return "";
    }

   private static List<Question> getHardcodedQuestions(int categoryId) {
    List<Question> list = new ArrayList<>();

    if (categoryId == 18) { // Computers - Java
        list.add(new Question("Which JVM component converts bytecode into native machine code at runtime?",
                new ArrayList<>(List.of("JIT Compiler", "Garbage Collector", "Class Loader", "Interpreter")), "JIT Compiler"));

        list.add(new Question("Which Java keyword prevents method overriding?",
                new ArrayList<>(List.of("final", "static", "private", "abstract")), "final"));

        list.add(new Question("Which collection maintains insertion order and does not allow duplicate elements?",
                new ArrayList<>(List.of("LinkedHashSet", "HashMap", "ArrayList", "TreeMap")), "LinkedHashSet"));

        list.add(new Question("What is the default value of an instance variable of type boolean?",
                new ArrayList<>(List.of("false", "true", "0", "null")), "false"));

        list.add(new Question("Which exception is checked at compile time?",
                new ArrayList<>(List.of("IOException", "ArithmeticException", "NullPointerException", "ArrayIndexOutOfBoundsException")), "IOException"));

        list.add(new Question("Which feature allows multiple methods with the same name but different parameters?",
                new ArrayList<>(List.of("Method Overloading", "Method Overriding", "Encapsulation", "Abstraction")), "Method Overloading"));

        list.add(new Question("Which interface is commonly used to sort objects with custom ordering?",
                new ArrayList<>(List.of("Comparator", "Runnable", "Serializable", "Cloneable")), "Comparator"));

        list.add(new Question("Which keyword is used to call the parent class constructor?",
                new ArrayList<>(List.of("super", "this", "parent", "base")), "super"));

        list.add(new Question("Which Java memory area stores objects created using new?",
                new ArrayList<>(List.of("Heap", "Stack", "Method Area", "Register")), "Heap"));

        list.add(new Question("Which block is always executed whether an exception occurs or not?",
                new ArrayList<>(List.of("finally", "catch", "throw", "throws")), "finally"));
    }

    else if (categoryId == 19) { // Maths - Class 10 level

    list.add(new Question("What is the value of x if 2x + 5 = 15?",
            new ArrayList<>(List.of("5", "10", "7", "4")), "5"));

    list.add(new Question("What is the square of 15?",
            new ArrayList<>(List.of("225", "215", "250", "125")), "225"));

    list.add(new Question("The HCF of 18 and 24 is:",
            new ArrayList<>(List.of("6", "12", "3", "8")), "6"));

    list.add(new Question("The LCM of 4 and 6 is:",
            new ArrayList<>(List.of("12", "24", "10", "6")), "12"));

    list.add(new Question("What is the distance between points (0,0) and (3,4)?",
            new ArrayList<>(List.of("5", "7", "4", "6")), "5"));

    list.add(new Question("If sin θ = 3/5, then cos θ is:",
            new ArrayList<>(List.of("4/5", "3/4", "5/4", "2/5")), "4/5"));

    list.add(new Question("The sum of angles of a triangle is:",
            new ArrayList<>(List.of("180°", "90°", "360°", "270°")), "180°"));

    list.add(new Question("What is the area of a circle with radius 7 cm? Use π = 22/7.",
            new ArrayList<>(List.of("154 cm²", "44 cm²", "49 cm²", "77 cm²")), "154 cm²"));

    list.add(new Question("For the quadratic equation x² - 5x + 6 = 0, the roots are:",
            new ArrayList<>(List.of("2 and 3", "1 and 6", "3 and 4", "2 and 4")), "2 and 3"));

    list.add(new Question("What is the median of 2, 4, 6, 8, 10?",
            new ArrayList<>(List.of("6", "5", "8", "4")), "6"));
}

    Collections.shuffle(list);
    return list;
}

    private static List<String> extractJsonArray(String source, String key) {
        List<String> list = new ArrayList<>();

        Pattern p = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*\\[(.*?)]", Pattern.DOTALL);
        Matcher m = p.matcher(source);

        if (m.find()) {
            String arrayBody = m.group(1);

            Matcher itemMatcher = Pattern.compile("\"((?:\\\\.|[^\"\\\\])*)\"").matcher(arrayBody);

            while (itemMatcher.find()) {
                list.add(cleanJsonString(itemMatcher.group(1)));
            }
        }

        return list;
    }

    private static String cleanJsonString(String text) {
        return text.replace("\\\"", "\"")
                .replace("\\/", "/")
                .replace("\\\\", "\\");
    }

    private static String decodeHtml(String text) {
        return text.replace("&quot;", "\"")
                .replace("&#039;", "'")
                .replace("&amp;", "&")
                .replace("&lt;", "<")
                .replace("&gt;", ">")
                .replace("&rsquo;", "'")
                .replace("&ldquo;", "\"")
                .replace("&rdquo;", "\"");
    }
}