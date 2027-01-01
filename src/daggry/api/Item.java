package daggry.api;

import java.util.function.Consumer;

public interface Item extends Thing {
    Item name(String name);

    Item stackSize(int size);

    Item texture(String file);

    Item lore(String... lines);

    Item glint();

    Item fireproof();

    Item fuel(double items);

    Item like(String item);

    Item durability(int uses);

    Item repairWith(String item);

    Item enchanting(int level);

    Item miningSpeed(double speed);

    Item damage(double damage);

    Item attackSpeed(double speed);

    Item armor(int points);

    Item wornTexture(String file);

    Item food(int hunger, double saturation);

    Item drink();

    Item alwaysEat();

    Item eatTime(double seconds);

    Item leftover(String item);

    Item onUse(Consumer<ItemUse> run);

    Item onEat(Consumer<ItemUse> run);

    Item onHit(Consumer<ItemHit> run);

    default Item repairWith(Thing item) {
        return repairWith(item.id());
    }

    default Item food(int hunger) {
        return food(hunger, Math.min(hunger * 1.2, 20));
    }

    default Item leftover(Thing item) {
        return leftover(item.id());
    }
}
