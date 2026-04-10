import java.util.ArrayList;
import java.util.List;

class SentenceSorter {
    private String originalSentence;
    private List<String> words;
    private List<String> betweenPunctuations;
    private String endPunctuation;

    public SentenceSorter(String sentence) {
        this.originalSentence = sentence;
        words = new ArrayList<>();
        betweenPunctuations = new ArrayList<>();
        parse();
    }

    private void parse() {
        String trimmed = originalSentence.trim();
        if (trimmed.isEmpty()) {
            endPunctuation = ".";
            return;
        }

        char lastChar = trimmed.charAt(trimmed.length() - 1);
        if (lastChar == '.' || lastChar == '!' || lastChar == '?') {
            endPunctuation = String.valueOf(lastChar);
            trimmed = trimmed.substring(0, trimmed.length() - 1);
        } else {
            endPunctuation = ".";
        }

        String[] parts = trimmed.split(" ");
        for (String part : parts) {
            if (part.isEmpty()) continue;

            char last = part.charAt(part.length() - 1);
            if (last == ',' || last == ';') {
                words.add(part.substring(0, part.length() - 1));
                betweenPunctuations.add(String.valueOf(last));
            } else {
                words.add(part);
                betweenPunctuations.add("");
            }
        }
    }

    private void sortWordsByLength() {
        words.sort((w1, w2) -> Integer.compare(w1.length(), w2.length()));
    }

    private String buildSentence() {
        StringBuilder sb = new StringBuilder();
        int wordCount = words.size();

        for (int i = 0; i < wordCount; i++) {
            sb.append(words.get(i));
            if (i < betweenPunctuations.size() && !betweenPunctuations.get(i).isEmpty()) {
                sb.append(betweenPunctuations.get(i));
            }
            if (i < wordCount - 1) sb.append(" ");
        }
        sb.append(endPunctuation);
        return sb.toString();
    }

    public String process() {
        sortWordsByLength();
        return buildSentence();
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Вариант 19. Задание: отсортируйте слова в предложении по возрастанию их длин, знаки препинания должны остаться на своих местах.");
        String[] testSentences = {
            "Hello, my name is Ivan!",
            "Привет, как дела?",
            "Абстракция, декомпозиция; обобщение",
            "Java is, powerful!"
        };

        for (String sentence : testSentences) {
            SentenceSorter sorter = new SentenceSorter(sentence);
            String result = sorter.process();
            System.out.println("Исходное: " + sentence);
            System.out.println("Результат: " + result);
            System.out.println();
        }
    }
}
