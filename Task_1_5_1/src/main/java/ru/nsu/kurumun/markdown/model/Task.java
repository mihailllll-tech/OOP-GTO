package ru.nsu.kurumun.markdown.model;

public final class Task extends Element {
    private final Text text;
    private final boolean completed;

    public Task(String text, boolean completed) {
        this.text = new Text(text);
        this.completed = completed;
    }

    @Override
    public String toMarkdown() {
        return "- " + listItem().replace("\n", "\n  ");
    }

    String listItem() {
        return (completed ? "[x] " : "[ ] ") + text.toMarkdown();
    }
}
