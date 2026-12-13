package ru.mpe.compat;
import net.neoforged.fml.ModList;
public final class ModPresence {
    private ModPresence() {}
    public static boolean isLoaded(String modId) { return ModList.get().isLoaded(modId); }
    public static String summary() {
        return "Create: " + status("create") + " | Sable: " + status("sable")
                + " | Aeronautics: " + status("aeronautics");
    }
    private static String status(String id) { return isLoaded(id) ? "detected" : "not detected"; }
}
