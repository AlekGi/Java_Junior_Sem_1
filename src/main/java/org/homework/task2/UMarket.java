package org.homework.task2;

import org.homework.task2.common.Food;
import org.homework.task2.common.Goods;
import org.homework.task2.goods.Notebook;
import org.homework.task2.goods.Pen;
import org.homework.task2.healthyFood.Chicken;
import org.homework.task2.healthyFood.Fruit;
import org.homework.task2.healthyFood.OliveOil;
import org.homework.task2.semiFinishedFood.Cheburek;
import org.homework.task2.semiFinishedFood.FrozenBarries;
import org.homework.task2.semiFinishedFood.Pelmeni;
import org.homework.task2.snack.Chips;
import org.homework.task2.snack.ChocolateBar;
import org.homework.task2.snack.PigtailCheese;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Магазин U-Market
 */
public class UMarket {

    //region Методы

    /**
     * Возвращение индекса товара
     * @param clazz
     * @param index
     * @return (T)good
     * @param <T>
     */
    public <T extends Goods> T getGoodByIndex(Class<T> clazz, int index){
        /*
        int counter = 1;
        for (var good: goods){
            if (clazz.isAssignableFrom(good.getClass())){
                if (index == counter++){
                    return (T)good;
                }
            }
        }
        return null;
         */
        AtomicInteger counter = new AtomicInteger(1);
        return goods.stream()
                .filter(clazz::isInstance)
                .filter(good -> index == counter.getAndIncrement())
                .map(clazz::cast)
                .findFirst()
                .orElse(null);
    }

    /**
     * Возвращение массива товаров
     * @param clazz
     * @param <T>
     */
    public <T extends Goods> Collection<T> getGoods(Class<T> clazz){
        /*Collection<T> list = new ArrayList<>();
        for (var good : goods){
            if (clazz.isAssignableFrom(good.getClass())){
                list.add((T)good);
            }
        }
        return list;*/
        return goods.stream()
                .filter(clazz::isInstance)
                .map(clazz::cast)
                .collect(Collectors.toSet());
    }

    /**
     * Распечатать список товаров по типу
     *
     * @param <T>
     */
    public <T extends Goods> void printGoods(Class<T> clazz) {

        /*
        int index = 1;
        for (var good : goods) {
            if (clazz.isInstance(good)){
                if (Food.class.isAssignableFrom(good.getClass())){
                    Food foodGoods = (Food) good;
                    System.out.printf("[%d] %s (Белки: %s Жиры: %s Углеводы: %s)\n", index++, good.getName(),
                            foodGoods.getFats() ? "Да" : "Нет",
                            foodGoods.getProteins() ? "Да" : "Нет",
                            foodGoods.getCarbohydrates() ? "Да" : "Нет");
                }
                else{
                    System.out.printf("[%d] %s\n", index++, good.getName());
                }
            }
        }
        */

        int [] counter = {1};

        goods.stream()
                .filter(clazz::isInstance)
                .forEach(good -> {
                    if (Food.class.isAssignableFrom(good.getClass())){
                        Food foodGoods = (Food) good;
                        System.out.printf("[%d] %s (Белки: %s Жиры: %s Углеводы: %s)\n",
                                counter[0]++, good.getName(),
                                foodGoods.getProteins() ? "Да" : "Нет",
                                foodGoods.getFats() ? "Да" : "Нет",
                                foodGoods.getCarbohydrates() ? "Да" : "Нет");
                    } else{
                        System.out.printf("[%d] %s\n", counter[0]++, good.getName());
                    }
                });
    }

    private void initializeGoods() {
        goods.add(new Pen());
        goods.add(new Notebook());

        goods.add(new Chicken());
        goods.add(new Fruit());
        goods.add(new OliveOil());

        goods.add(new PigtailCheese());
        goods.add(new Chips());
        goods.add(new ChocolateBar());

        goods.add(new Cheburek());
        goods.add(new FrozenBarries());
        goods.add(new Pelmeni());
    }

    //endregion

    //region Конструкторы

    public UMarket() {
        goods = new ArrayList<>();
        initializeGoods();
    }

    //endregion

    //region Поля
    /**
     * Товары в магазине
     */
    private final Collection<Goods> goods;

    //endregion
}
