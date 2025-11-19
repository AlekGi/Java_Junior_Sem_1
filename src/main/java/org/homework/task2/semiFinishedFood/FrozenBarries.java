package org.homework.task2.semiFinishedFood;

import org.homework.task2.common.SemiFinishedFood;

/**
 * Замороженные ягоды
 */
public class FrozenBarries implements SemiFinishedFood {
    @Override
    public boolean getProteins() {
        return false;
    }

    @Override
    public boolean getFats() {
        return false;
    }

    @Override
    public boolean getCarbohydrates() {
        return true;
    }

    @Override
    public String getName() {
        return "Замороженные ягоды";
    }
}
