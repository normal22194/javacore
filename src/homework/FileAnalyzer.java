
package homework;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileAnalyzer {

    // Կարդալ ֆայլը և վերադարձնել դրա
    // ամբողջ պարունակությունը որպես String։

    public String readFile(String path) throws IOException {
        return Files.readString(Paths.get(path));
    }

    // Հաշվել ֆայլում բոլոր բառերի քանակը։

    public int countWords(String path) throws IOException {
        String text = readFile(path);

        int count = 0;
        boolean inWord = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }

        return count;
    }

    // Հաշվել ֆայլում բոլոր սիմվոլների քանակը՝
    // ներառյալ բացատները և տողադարձերը։

    public int countCharacters(String path) throws IOException {
        String text = readFile(path);

        return text.length();
    }

    // Հաշվել ֆայլում տողերի քանակը։

    public int countLines(String path) throws IOException {
        String text = readFile(path);

        if (text.isEmpty()) {
            return 0;
        }

        int count = 1;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == '\n') {
                count++;
            }
        }

        if (text.charAt(text.length() - 1) == '\n') {
            count--;
        }

        return count;
    }

    // Հաշվել տրված բառի հանդիպումների քանակը։
    // Մեծատառերն ու փոքրատառերը տարբերություն չպետք է ունենան։

    public int countWordOccurrences(String path, String word)
            throws IOException {

        String text = readFile(path).toLowerCase();
        word = word.toLowerCase();

        String[] words = text.split(" ");

        int count = 0;

        for (int i = 0; i < words.length; i++) {
            String currentWord = words[i];

            currentWord = currentWord.replace(".", "");
            currentWord = currentWord.replace(",", "");
            currentWord = currentWord.replace("!", "");
            currentWord = currentWord.replace("?", "");
            currentWord = currentWord.replace(":", "");
            currentWord = currentWord.replace(";", "");

            if (currentWord.equals(word)) {
                count++;
            }
        }

        return count;
    }

    // Գտնել և վերադարձնել ֆայլի ամենաերկար բառը։
    // Եթե ֆայլը դատարկ է, վերադարձնել դատարկ String։

    public String findLongestWord(String path) throws IOException {
        String text = readFile(path);

        String[] words = text.split(" ");

        String longestWord = "";

        for (int i = 0; i < words.length; i++) {
            String currentWord = words[i];

            currentWord = currentWord.replace(".", "");
            currentWord = currentWord.replace(",", "");
            currentWord = currentWord.replace("!", "");
            currentWord = currentWord.replace("?", "");
            currentWord = currentWord.replace(":", "");
            currentWord = currentWord.replace(";", "");

            if (currentWord.length() > longestWord.length()) {
                longestWord = currentWord;
            }
        }

        return longestWord;
    }

    // Հաշվել ֆայլում տրված սիմվոլի հանդիպումների քանակը։

    public int countCharacter(String path, char c) throws IOException {
        String text = readFile(path);

        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == c) {
                count++;
            }
        }

        return count;
    }

    // Գտնել ֆայլում ամենաերկար տողը և վերադարձնել այն։

    public String findLongestLine(String path) throws IOException {
        String text = readFile(path);

        if (text.isEmpty()) {
            return "";
        }

        String[] lines = text.split("\n");

        String longestLine = "";

        for (int i = 0; i < lines.length; i++) {
            String currentLine = lines[i];

            if (currentLine.endsWith("\r")) {
                currentLine = currentLine.substring(0, currentLine.length() - 1);
            }

            if (currentLine.length() > longestLine.length()) {
                longestLine = currentLine;
            }
        }

        return longestLine;
    }

}
