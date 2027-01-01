package daggry.api;

public interface Values {
    boolean has(String name);

    String text(String name);

    int number(String name);

    double decimal(String name);

    default String text(String name, String otherwise) {
        return has(name) ? text(name) : otherwise;
    }

    default int number(String name, int otherwise) {
        return has(name) ? number(name) : otherwise;
    }

    default double decimal(String name, double otherwise) {
        return has(name) ? decimal(name) : otherwise;
    }
}
