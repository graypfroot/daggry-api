package daggry.api;

public interface Recipe {
    Recipe from(String item, int count);

    Recipe shape(String... rows);

    Recipe with(char letter, String item);

    default Recipe from(String item) {
        return from(item, 1);
    }

    default Recipe from(Thing item, int count) {
        return from(item.id(), count);
    }

    default Recipe from(Thing item) {
        return from(item.id(), 1);
    }

    default Recipe with(char letter, Thing item) {
        return with(letter, item.id());
    }
}
