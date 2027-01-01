package daggry.api;

import java.util.function.Consumer;

public interface Client {
    void onReceive(String message, Consumer<ClientMessage> run);

    void onTick(Runnable run);

    void send(String message, Object... values);

    boolean canSend();

    String name();

    Place place();

    int ping();

    void tell(String text);

    void hint(String text);

    void title(String big, String small);

    void sound(String sound);

    default void title(String text) {
        title(text, "");
    }
}
