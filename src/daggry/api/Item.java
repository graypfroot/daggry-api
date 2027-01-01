package daggry.api;

import java.util.function.Consumer;

public interface Item extends Thing {
    Item name(String name);

    Item stackSize(int size);

    Item texture(String file);

    Item onUse(Consumer<ItemUse> run);
}
