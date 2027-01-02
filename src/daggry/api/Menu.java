package daggry.api;

import java.util.function.Consumer;

public interface Menu {
    Menu button(char letter, String item, String text, Consumer<MenuClick> run);

    Menu button(String item, String text, Consumer<MenuClick> run);

    Menu item(char letter, String item, String text);

    Menu slot(char letter, String... only);

    Menu output(char letter);

    default Menu button(char letter, Thing item, String text, Consumer<MenuClick> run) {
        return button(letter, item.id(), text, run);
    }

    default Menu button(Thing item, String text, Consumer<MenuClick> run) {
        return button(item.id(), text, run);
    }

    default Menu item(char letter, Thing item, String text) {
        return item(letter, item.id(), text);
    }

    default Menu slot(char letter, Thing only) {
        return slot(letter, only.id());
    }
}
