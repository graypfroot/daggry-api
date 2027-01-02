package daggry.api;

import java.util.function.Consumer;

public interface Window {
    Window text(String text);

    Window item(String item, String text);

    Window input(String name, String now);

    Window number(String name, int least, int most, int now);

    Window yes(String name, boolean now);

    Window choice(String name, String... choices);

    Window button(String text, Consumer<WindowUse> run);

    default Window item(Thing item, String text) {
        return item(item.id(), text);
    }
}
