package daggry.api;

public interface Mob extends Living, Thing {
    void name(String name);

    void remove();
}
