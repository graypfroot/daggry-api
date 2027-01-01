package daggry.api;

import java.util.Set;

public interface Data {
    boolean has(String name);

    void remove(String name);

    Set<String> names();

    void set(String name, String value);

    void set(String name, int value);

    void set(String name, double value);

    void set(String name, boolean value);

    void set(String name, Place value);

    String text(String name, String otherwise);

    int number(String name, int otherwise);

    double decimal(String name, double otherwise);

    boolean yes(String name, boolean otherwise);

    Place place(String name, Place otherwise);
}
