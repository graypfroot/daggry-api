package daggry.api;

import java.util.function.BiPredicate;

final class Group {
    static volatile BiPredicate<String, String> has = (group, id) -> false;
}
