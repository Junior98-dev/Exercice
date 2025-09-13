package exercice3;

public class Router implements Connectable, Updatable {
    private boolean connected;
    private String version;

    public Router(String version) {
        this.version = version;
    }

    // Connectable
    @Override
    public void connect() {
        connected = true;
        System.out.println("Router connected to internet.");
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println("Router disconnected.");
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    // Updatable
    @Override
    public void checkForUpdates() {
        System.out.println("Router checking for firmware updates...");
    }

    @Override
    public void installUpdate(String version) {
        this.version = version;
        System.out.println("Router updated to version " + version);
    }

    @Override
    public String getCurrentVersion() {
        return version;
    }
}
