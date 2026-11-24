package com.dzollo.hw4.tests;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.dzollo.hw4.BaseTest;
import com.dzollo.hw4.pages.CheckboxesPage;

@Tag("checkboxes")
@DisplayName("Checkboxes")
class CheckboxesTests extends BaseTest {

        @Test
        @Tag("smoke")
        @Timeout(90)
        @DisplayName("Начальное состояние чекбоксов")
        void shouldHaveDefaultState() {
                final CheckboxesPage checkboxesPage = new CheckboxesPage(page()).get();

                assertAll("Начальное состояние",
                                () -> assertFalse(checkboxesPage.isChecked(0),
                                                "Первый чекбокс должен быть изначально не выбран"),
                                () -> assertTrue(checkboxesPage.isChecked(1),
                                                "Второй чекбокс должен быть изначально выбран"));
        }

        @Test
        @Tag("regression")
        @DisplayName("Выбрать первый и снять выбор со второго")
        void shouldCheckFirstAndUncheckSecondCheckbox() {
                final CheckboxesPage checkboxesPage = new CheckboxesPage(page()).get()
                                .check(0)
                                .uncheck(1);

                assertAll("Состояние после переключения",
                                () -> assertTrue(checkboxesPage.isChecked(0),
                                                "Первый чекбокс должен стать выбранным"),
                                () -> assertFalse(checkboxesPage.isChecked(1),
                                                "Второй чекбокс должен стать не выбранным"));
        }

        @ParameterizedTest(name = "Переключение чекбокса с индексом {0}")
        @ValueSource(ints = { 0, 1 })
        void shouldToggleCheckbox(final int index) {
                final CheckboxesPage checkboxesPage = new CheckboxesPage(page()).get();
                final boolean initial = checkboxesPage.isChecked(index);

                checkboxesPage.toggle(index);

                assertEquals(!initial, checkboxesPage.isChecked(index),
                                "Состояние чекбокса должно измениться на противоположное");
        }
}