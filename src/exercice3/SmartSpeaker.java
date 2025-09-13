package exercice3;

public class SmartSpeaker implements Controllable,Connectable,Updatable{
    private boolean connected;
    private boolean on;
    private String version;

    public SmartSpeaker(String version) {
        this.version = version;
    }

    // Connectable
    @Override
    public void connect() {
        connected = true;
        System.out.println("SmartSpeaker connected to Wi-Fi.");
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println("SmartSpeaker disconnected.");
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    // Controllable
    @Override
    public void turnOn() {
        on = true;
        System.out.println("SmartSpeaker is ON.");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("SmartSpeaker is OFF.");
    }

    @Override
    public boolean isOn() {
        return on;
    }

    // Updatable
    @Override
    public void checkForUpdates() {
        System.out.println("SmartSpeaker checking for updates...");
    }

    @Override
    public void installUpdate(String version) {
        this.version = version;
        System.out.println("SmartSpeaker updated to version " + version);
    }

    @Override
    public String getCurrentVersion() {
        return version;
    }
}
