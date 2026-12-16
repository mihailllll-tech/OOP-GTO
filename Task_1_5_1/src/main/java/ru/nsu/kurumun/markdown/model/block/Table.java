package ru.nsu.kurumun.markdown.model.block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringJoiner;
import ru.nsu.kurumun.markdown.model.Element;
import ru.nsu.kurumun.markdown.model.inline.Text;
import ru.nsu.kurumun.markdown.util.MarkdownSyntax;

public final class Table extends Element {
    public enum Alignment {
        LEFT("---"),
        CENTER(":---:"),
        RIGHT("---:");

        private final String delimiter;

        Alignment(String delimiter) {
            this.delimiter = delimiter;
        }
    }

    private final List<Alignment> alignments;
    private final List<List<String>> rows;

    private Table(List<Alignment> alignments, List<List<String>> rows) {
        this.alignments = List.copyOf(alignments);
        this.rows = List.copyOf(rows);
    }

    @Override
    public String toMarkdown() {
        StringJoiner table = new StringJoiner("\n");
        table.add(renderRow(rows.getFirst()));

        List<String> delimiters = new ArrayList<>();
        for (Alignment alignment : alignments) {
            delimiters.add(alignment.delimiter);
        }
        table.add(renderRow(delimiters));

        for (int index = 1; index < rows.size(); index++) {
            table.add(renderRow(rows.get(index)));
        }
        return table.toString();
    }

    private static String renderRow(List<String> cells) {
        return "| " + String.join(" | ", cells) + " |";
    }

    public static final class Builder {
        private final List<List<String>> rows = new ArrayList<>();
        private List<Alignment> alignments = List.of();
        private int rowLimit = Integer.MAX_VALUE;

        public Builder withAlignments(List<Alignment> alignments) {
            this.alignments = List.copyOf(alignments);
            return this;
        }

        public Builder withRowLimit(int rowLimit) {
            if (rowLimit < 1) {
                throw new IllegalArgumentException("Лимит должен включать хотя бы заголовок");
            }
            this.rowLimit = rowLimit;
            return this;
        }

        public Builder addRow(List<?> cells) {
            if (cells.isEmpty() || (!rows.isEmpty() && cells.size() != rows.getFirst().size())) {
                throw new IllegalArgumentException("Строки должны иметь одинаковое число ячеек");
            }

            List<String> row = new ArrayList<>();
            for (Object cell : cells) {
                String markdown = cell instanceof Element element
                        ? element.toMarkdown() : new Text(String.valueOf(cell)).toMarkdown();
                row.add(MarkdownSyntax.normalizeLines(markdown)
                        .replace("|", "\\|").replace("\n", "<br>"));
            }
            rows.add(List.copyOf(row));
            return this;
        }

        public Table build() {
            if (rows.isEmpty()) {
                throw new IllegalStateException("Добавьте строку заголовков");
            }

            int columns = rows.getFirst().size();
            List<Alignment> columnAlignments = alignments.isEmpty()
                    ? Collections.nCopies(columns, Alignment.LEFT) : alignments;
            if (columnAlignments.size() != columns) {
                throw new IllegalStateException("Задайте одно выравнивание на каждый столбец");
            }

            return new Table(columnAlignments, rows.subList(0, Math.min(rows.size(), rowLimit)));
        }
    }
}
