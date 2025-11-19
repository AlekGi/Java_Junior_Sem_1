package org.homework.task2.snack;

import org.homework.task2.common.Snack;

/**
 * Чипсы
 */
public class Chips implements Snack {
    @Override
    public boolean getProteins() {
        return false;
    }

    @Override
    public boolean getFats() {
        return true;
    }

    @Override
    public boolean getCarbohydrates() {
        return false;
    }

    @Override
    public String getName() {
        return "Чипсы";
    }
}
