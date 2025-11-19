package org.homework.task2.healthyFood;

import org.homework.task2.common.HealthyFood;

/**
 * Фрукты
 */
public class Fruit implements HealthyFood {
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
        return "Фрукты";
    }
}
