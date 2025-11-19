package org.homework.task2.common;

/**
 * Еда
 */
public interface Food extends Goods {

    /**
     * Получить наличие протеинов в еде
     * @return Наличие протеинов
     */
    boolean getProteins();

    /**
     * Получить наличие жиров в еде
     * @return Наличие жиров
     */
    boolean getFats();

    /**
     * Получить наличие углеводов в еде
     * @return Наличие углеводов
     */
    boolean getCarbohydrates();
}
