package org.homework.task2.snack;

import org.homework.task2.common.Snack;

/**
 * Сыр-косичка
 */
public class PigtailCheese implements Snack {
    @Override
    public boolean getProteins() {
        return true;
    }

    @Override
    public boolean getFats() {
        return false;
    }

    @Override
    public boolean getCarbohydrates() {
        return false;
    }

    @Override
    public String getName() {
        return "Сыр-косичка";
    }
}
