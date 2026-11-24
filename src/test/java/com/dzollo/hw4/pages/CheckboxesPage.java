package com.dzollo.hw4.pages;

import com.dzollo.hw4.elements.Checkbox;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckboxesPage extends BasePage<CheckboxesPage> {
    private static final String PATH = "/checkboxes";

    // якорь - форма с id, дальше только семантика (type=checkbox)
    private static final String ALL_CHECKBOXES = "css=#checkboxes input[type='checkbox']";
    // позиция чекбокса среди соседей - часть самого селектора (нумерация с 1),
    // а не .nth() по результату поиска
    private static final String CHECKBOX_BY_NUMBER = "css=#checkboxes input[type='checkbox']:nth-of-type(%d)";

    private final Locator checkboxes;

    public CheckboxesPage(final Page page) {
        super(page);
        checkboxes = page.locator(ALL_CHECKBOXES);
    }

    @Override
    protected void load() {
        openPath(PATH);
    }

    @Override
    protected void isLoaded() {
        require(isCurrentUrlContains(PATH), "Страница чекбоксов не открыта, url: " + currentUrl());
        checkboxes.first().waitFor();
    }

    public int count() {
        return checkboxes.count();
    }

    /**
     * @param index индекс с нуля (как и раньше), в селектор уходит номер с единицы
     */
    public Checkbox checkbox(final int index) {
        final int number = index + 1;
        return new Checkbox(page().locator(String.format(CHECKBOX_BY_NUMBER, number)),
                "Checkbox #" + number);
    }

    public boolean isChecked(final int index) {
        return checkbox(index).isChecked();
    }

    // ---- Chain of invocations ----

    public CheckboxesPage check(final int index) {
        checkbox(index).check();
        return this;
    }

    public CheckboxesPage uncheck(final int index) {
        checkbox(index).uncheck();
        return this;
    }

    public CheckboxesPage toggle(final int index) {
        checkbox(index).toggle();
        return this;
    }
}