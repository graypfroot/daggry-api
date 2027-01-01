package daggry.api;

import java.util.function.Consumer;

public interface CustomBlock extends Block {
    CustomBlock name(String name);

    CustomBlock texture(String file);

    CustomBlock texture(String top, String sides, String bottom);

    CustomBlock like(String block);

    CustomBlock hardness(double hardness);

    CustomBlock tool(String tool);

    CustomBlock tool(String tool, String level);

    CustomBlock light(int level);

    CustomBlock sound(String sound);

    CustomBlock drops(String item, int count);

    CustomBlock fuel(double items);

    CustomBlock onUse(Consumer<BlockUse> run);

    default CustomBlock drops(String item) {
        return drops(item, 1);
    }

    default CustomBlock drops(Thing item, int count) {
        return drops(item.id(), count);
    }

    default CustomBlock drops(Thing item) {
        return drops(item.id(), 1);
    }
}
