package org.homework.task2;

import org.homework.task2.common.Food;
import org.homework.task2.common.Goods;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Корзина
 *
 * @param <T> Товары
 */
public class Cart<T extends Food> {

    private final ArrayList<T> foodStuffs;
    private final UMarket market;
    private final Class<T> clazz;

    public Cart(Class<T> clazz, UMarket market) {
        foodStuffs = new ArrayList<>();
        this.market = market;
        this.clazz = clazz;
    }

    public Collection<T> getFoodStuffs() {
        return foodStuffs;
    }

    /**
     * Распечатать товары в корзине
     */
    public void printCart() {
        AtomicInteger index = new AtomicInteger(1);
        foodStuffs.forEach(food -> {
            System.out.printf("[%d] %s (Белки: %s Жиры: %s Углеводы: %s)\n",
                    index.getAndIncrement(), food.getName(),
                    food.getProteins() ? "Да" : "Нет",
                    food.getFats() ? "Да" : "Нет",
                    food.getCarbohydrates() ? "Да" : "Нет");
        });
    }

    /**
     * Балансировка корзины
     */
    public void cartBalancing() {
        boolean proteins = false;
        boolean fats = false;
        boolean carbohydrates = false;

        for (var food : foodStuffs) {
            if (!proteins && food.getProteins())
                proteins = true;
            else if (!fats && food.getFats())
                fats = true;
            else if (!carbohydrates && food.getCarbohydrates())
                carbohydrates = true;
            if (proteins && fats && carbohydrates)
                break;
        }

        if (proteins && fats && carbohydrates) {
            System.out.println("Корзина уже сбалансирована по БЖУ");
            return;
        }

        for (var food : market.getGoods(Food.class)) {
            if (!proteins && !food.getProteins()) {
                proteins = true;
                foodStuffs.add((T) food);
            } else if (!fats && food.getFats()) {
                fats = true;
                foodStuffs.add((T) food);
            } else if (!carbohydrates && food.getCarbohydrates()) {
                carbohydrates = true;
                foodStuffs.add((T) food);
            }
            if (proteins && fats && carbohydrates)
                break;
        }
        if (proteins && fats && carbohydrates)
            System.out.println("Корзина уже сбалансирована по БЖУ");
        else
            System.out.println("Невозможно сбалансировать корзину по БЖУ");
    }
}
