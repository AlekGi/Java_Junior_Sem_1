package org.homework.task2.semiFinishedFood;

import org.homework.task2.common.SemiFinishedFood;

/**
 * Пельмени
 */
public class Pelmeni implements SemiFinishedFood {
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
        return "Пельмени";
    }
}
