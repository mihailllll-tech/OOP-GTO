package ru.nsu.kurumun.markdown.util;

import java.util.Objects;

public final class MarkdownSyntax {
    private static final String SPECIAL_CHARACTERS = "\\`*_[]<>~&#";

    private MarkdownSyntax() {
    }

    public static String normalizeLines(String value) {
        return Objects.requireNonNull(value).replace("\r\n", "\n").replace('\r', '\n');
    }

    public static String singleLine(String value) {
        return normalizeLines(value).replace('\n', ' ');
    }

    public static String escapeText(String value) {
        StringBuilder result = new StringBuilder();
        for (int index = 0; index < value.length(); index++) {
            char character = value.charAt(index);
            if (SPECIAL_CHARACTERS.indexOf(character) >= 0) {
                result.append('\\');
            }
            result.append(character);
        }
        return result.toString()
                .replaceAll("(?m)^([ \\t]*)([=+\\-])", "$1\\\\$2")
                .replaceAll("(?m)^([ \\t]*\\d+)([.)])(?=[ \\t])", "$1\\\\$2");
    }

    public static String linkDestination(String value) {
        String url = normalizeLines(value);
        if (url.indexOf('\n') >= 0) {
            throw new IllegalArgumentException("Ссылка должна занимать одну строку");
        }

        String escaped = url.replace("\\", "\\\\")
                .replace("<", "\\<").replace(">", "\\>");
        if (url.chars().anyMatch(Character::isWhitespace)) {
            return "<" + escaped + ">";
        }
        return escaped.replace("(", "\\(").replace(")", "\\)");
    }

    public static String codeDelimiter(String code, int minimumLength) {
        int longest = 0;
        int current = 0;
        for (int index = 0; index < code.length(); index++) {
            if (code.charAt(index) == '`') {
                current++;
                longest = Math.max(longest, current);
            } else {
                current = 0;
            }
        }
        return "`".repeat(Math.max(minimumLength, longest + 1));
    }
}
