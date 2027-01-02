package daggry.api;

import java.util.List;

public interface Setting {
    Setting about(String text);

    Setting between(double least, double most);

    Setting choices(String... choices);

    boolean yes();

    int number();

    double decimal();

    String text();

    List<String> list();
}
