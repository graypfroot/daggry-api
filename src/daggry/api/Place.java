package daggry.api;

public record Place(String world, double x, double y, double z, float yaw, float pitch) {
    public Place(String world, double x, double y, double z) {
        this(world, x, y, z, 0, 0);
    }

    public Place move(double x, double y, double z) {
        return new Place(world, this.x + x, this.y + y, this.z + z, yaw, pitch);
    }

    public Place ahead(double distance) {
        double yaw = Math.toRadians(this.yaw), pitch = Math.toRadians(this.pitch);
        return move(-Math.sin(yaw) * Math.cos(pitch) * distance, -Math.sin(pitch) * distance, Math.cos(yaw) * Math.cos(pitch) * distance);
    }

    private static String full(String world) {
        return world.contains(":") ? world : "minecraft:" + world;
    }

    public double distance(Place other) {
        if (!full(world).equals(full(other.world))) return Double.POSITIVE_INFINITY;
        return Math.sqrt((x - other.x) * (x - other.x) + (y - other.y) * (y - other.y) + (z - other.z) * (z - other.z));
    }
}
