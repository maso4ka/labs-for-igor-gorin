package ru.nsu.ineverovich.task151.markdown.block;

import ru.nsu.ineverovich.task151.markdown.Element;

/** Пункт списка задач с отметкой о выполнении. */
public final class Task extends Element {
    /**
     * Создаёт задачу.
     *
     * @param description описание задачи
     * @param completed выполнена ли задача
     */
    public Task(String description, boolean completed) {
        super((completed ? "- [x] " : "- [ ] ") + singleLine(description));
    }
}
