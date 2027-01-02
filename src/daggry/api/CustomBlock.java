package daggry.api;

import java.util.function.Consumer;

public interface CustomBlock extends Block {
    CustomBlock name(String name);

    CustomBlock texture(String file);

    CustomBlock texture(String top, String sides, String bottom);

    CustomBlock front(String file);

    CustomBlock shape(String shape);

    CustomBlock like(String block);

    CustomBlock hardness(double hardness);

    CustomBlock unbreakable();

    CustomBlock tool(String tool);

    CustomBlock tool(String tool, String level);

    CustomBlock light(int level);

    CustomBlock sound(String sound);

    CustomBlock sound(String when, String sound);

    CustomBlock drops(String item, int least, int most);

    CustomBlock silkTouch();

    CustomBlock fortune();

    CustomBlock xp(int least, int most);

    CustomBlock fuel(double items);

    CustomBlock falls();

    CustomBlock slippery();

    CustomBlock bouncy();

    CustomBlock walkThrough();

    CustomBlock growsOn(String... blocks);

    CustomBlock states(String... names);

    CustomBlock light(String state, int level);

    CustomBlock power(int level);

    CustomBlock power(String state, int level);

    CustomBlock slots(int size);

    CustomBlock slots(Menu menu);

    CustomBlock onUse(Consumer<BlockUse> run);

    CustomBlock onPlace(Consumer<BlockPlace> run);

    CustomBlock onRemove(Consumer<BlockEvent> run);

    CustomBlock onStep(Consumer<BlockStep> run);

    CustomBlock onStep(double seconds, Consumer<BlockStep> run);

    CustomBlock onPower(Consumer<BlockEvent> run);

    CustomBlock every(double seconds, Consumer<BlockEvent> run);

    default CustomBlock like(Block block) {
        return like(block.id());
    }

    default CustomBlock growsOn(Block block) {
        return growsOn(block.id());
    }

    default CustomBlock xp(int points) {
        return xp(points, points);
    }

    default CustomBlock drops(String item) {
        return drops(item, 1, 1);
    }

    default CustomBlock drops(String item, int count) {
        return drops(item, count, count);
    }

    default CustomBlock drops(Thing item, int least, int most) {
        return drops(item.id(), least, most);
    }

    default CustomBlock drops(Thing item, int count) {
        return drops(item.id(), count);
    }

    default CustomBlock drops(Thing item) {
        return drops(item.id(), 1);
    }
}
