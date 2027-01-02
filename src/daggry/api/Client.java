package daggry.api;

import java.util.function.Consumer;

public interface Client {
    void onReceive(String message, Consumer<ClientMessage> run);

    void onTick(Runnable run);

    Setting setting(String name, boolean normal);

    Setting setting(String name, int normal);

    Setting setting(String name, double normal);

    Setting setting(String name, String normal);

    void send(String message, Object... values);

    boolean canSend();

    String name();

    Place place();

    int ping();

    void tell(String text);

    void hint(String text);

    void title(String big, String small);

    void draw(String where, String text);

    void draw(String where, double part, String color);

    void sound(String sound, double volume, double pitch);

    default void title(String text) {
        title(text, "");
    }

    default void sound(String sound) {
        sound(sound, 1, 1);
    }
}
