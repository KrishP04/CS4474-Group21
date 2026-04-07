package model;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class WordRepository {

    private static final String BUILT_IN_FILE = "assets/wordlists/built_in_words.csv";
    private static final String CUSTOM_FILE = "assets/wordlists/custom_words.csv";
    private static final String CUSTOM_HEADER = "prompt,answer,hint,level";

    private final List<Word> builtInWords;
    private final List<Word> customWords;

    public WordRepository() {
        ensureCustomFileExists();
        builtInWords = loadWordsFromCsv(BUILT_IN_FILE, false, false);
        customWords = loadWordsFromCsv(CUSTOM_FILE, true, true);

        System.out.println("Built-in words loaded: " + builtInWords.size());
        System.out.println("Custom words loaded: " + customWords.size());
    }

    public List<Word> getWordsByLevel(String level) {
        return getBuiltInWordsByLevel(level);
    }

    public List<Word> getBuiltInWordsByLevel(String level) {
        List<Word> result = new ArrayList<>();
        for (Word word : builtInWords) {
            if (word.getLevel().trim().equalsIgnoreCase(level.trim())) {
                result.add(word);
            }
        }
        return result;
    }

    public List<Word> getCustomWordsByLevel(String level) {
        List<Word> result = new ArrayList<>();
        for (Word word : customWords) {
            if (word.getLevel().trim().equalsIgnoreCase(level.trim())) {
                result.add(word);
            }
        }
        return result;
    }

    public List<Word> getWordsBySourceAndLevel(String source, String level) {
        System.out.println("Requested source: " + source + ", level: " + level);

        if ("Custom".equalsIgnoreCase(source)) {
            List<Word> words = getCustomWordsByLevel(level);
            System.out.println("Custom words returned: " + words.size());
            return words;
        }

        List<Word> words = getBuiltInWordsByLevel(level);
        System.out.println("Built-in words returned: " + words.size());
        return words;
    }

    public List<Word> getAllCustomWords() {
        return new ArrayList<>(customWords);
    }

    public boolean addCustomWord(Word word) {
        if (word == null) {
            return false;
        }

        customWords.add(word);

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(CUSTOM_FILE, true), StandardCharsets.UTF_8))) {

            File file = new File(CUSTOM_FILE);
            if (file.length() == 0) {
                writer.write(CUSTOM_HEADER);
                writer.newLine();
            } else {
                writer.newLine();
            }

            writer.write(word.toCsvRow());
            writer.flush();
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            customWords.remove(word);
            return false;
        }
    }

    public boolean addCustomWord(String prompt, String answer, String hint, String level) {
        if (prompt == null || answer == null || hint == null || level == null) {
            return false;
        }

        prompt = prompt.trim();
        answer = answer.trim();
        hint = hint.trim();
        level = level.trim();

        if (prompt.isEmpty() || answer.isEmpty() || hint.isEmpty() || level.isEmpty()) {
            return false;
        }

        Word newWord = new Word(prompt, answer, level, hint, true);
        return addCustomWord(newWord);
    }

    private void ensureCustomFileExists() {
        File file = new File(CUSTOM_FILE);
        File parent = file.getParentFile();

        try {
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            if (!file.exists()) {
                try (BufferedWriter writer = new BufferedWriter(
                        new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
                    writer.write(CUSTOM_HEADER);
                    writer.flush();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Word> loadWordsFromCsv(String path, boolean custom, boolean customFileFormat) {
        List<Word> words = new ArrayList<>();

        File file = new File(path);
        System.out.println("Trying to load CSV from: " + file.getAbsolutePath());

        if (!file.exists()) {
            System.out.println("CSV file not found: " + file.getAbsolutePath());
            return words;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                List<String> parts = parseCsvLine(line);
                while (parts.size() < 4) {
                    parts.add("");
                }

                String prompt;
                String answer;
                String hint;
                String level;

                if (customFileFormat) {
                    // custom file format: prompt,answer,hint,level
                    prompt = parts.get(0).trim();
                    answer = parts.get(1).trim();
                    hint = parts.get(2).trim();
                    level = parts.get(3).trim();

                    if (prompt.equalsIgnoreCase("prompt")
                            && answer.equalsIgnoreCase("answer")
                            && hint.equalsIgnoreCase("hint")
                            && level.equalsIgnoreCase("level")) {
                        continue;
                    }
                } else {
                    // built-in file format: answer,prompt,hint,level
                    answer = parts.get(0).trim();
                    prompt = parts.get(1).trim();
                    hint = parts.get(2).trim();
                    level = parts.get(3).trim();

                    if (answer.equalsIgnoreCase("answer")
                            && prompt.equalsIgnoreCase("prompt")
                            && hint.equalsIgnoreCase("hint")
                            && level.equalsIgnoreCase("level")) {
                        continue;
                    }
                }

                if (prompt.isEmpty() || answer.isEmpty() || hint.isEmpty() || level.isEmpty()) {
                    System.out.println("Skipping bad row: " + line);
                    continue;
                }

                words.add(new Word(prompt, answer, level, hint, custom));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return words;
    }

    private List<String> parseCsvLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (ch == ',' && !inQuotes) {
                result.add(current.toString());
                current.setLength(0);
            } else {
                current.append(ch);
            }
        }

        result.add(current.toString());
        return result;
    }
}