package model;

public class Word {
    private final String prompt;
    private final String answer;
    private final String level;
    private final String hint;
    private final boolean custom;

    public Word(String prompt, String answer, String level, String hint, boolean custom) {
        this.prompt = prompt;
        this.answer = answer;
        this.level = level;
        this.hint = hint;
        this.custom = custom;
    }

    public String getPrompt() {
        return prompt;
    }

    public String getAnswer() {
        return answer;
    }

    public String getLevel() {
        return level;
    }

    public String getHint() {
        return hint;
    }

    public boolean isCustom() {
        return custom;
    }

    public String toCsvRow() {
        return escapeCsv(prompt) + "," +
               escapeCsv(answer) + "," +
               escapeCsv(hint) + "," +
               escapeCsv(level);
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}