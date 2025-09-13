package exercice3;

public interface Updatable {
    void checkForUpdates();
    void installUpdate(String version);
    String getCurrentVersion();
}
