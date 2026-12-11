
package homework;

import java.io.IOException;

public class FileAnalyzerMain {

    public static void main(String[] args) {

        FileAnalyzer analyzer = new FileAnalyzer();

        String path = "sample.txt";

        try {
            System.out.println("file contents:");
            System.out.println(analyzer.readFile(path));

            System.out.println("total words: " + analyzer.countWords(path));

            System.out.println("total characters: " + analyzer.countCharacters(path));

            System.out.println("total lines: " + analyzer.countLines(path));

            System.out.println("java occurrences: " +
                    analyzer.countWordOccurrences(path, "java"));

            System.out.println("longest word: " +
                    analyzer.findLongestWord(path));

            System.out.println("character 'a' count: " +
                    analyzer.countCharacter(path, 'a'));

            System.out.println("longest line: " +
                    analyzer.findLongestLine(path));

        } catch (IOException e) {
            System.out.println("error reading file: " + e.getMessage());
        }
    }
}
