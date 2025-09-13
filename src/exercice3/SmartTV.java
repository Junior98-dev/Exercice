package exercice3;

public class SmartTV implements Connectable,Controllable,Updatable{

    private boolean connected;
    private boolean on;
    private String version;

    public SmartTV(String version) {
        this.version = version;
    }

    //Connectable
    @Override
    public void connect() {
        connected = true;
        System.out.println("SmartTV Connected.");
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println("SmartTV disconnected.");
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    //Controllable
    @Override
    public void turnOn() {
        System.out.println("SmartTV turned on");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("SmartTV turned off");
    }

    @Override
    public boolean isOn() {
        on = true;
        return false;
    }
    //Updatable
    @Override
    public void checkForUpdates() {
        System.out.println("SmartTV checking for updates ...");
    }

    @Override
    public void installUpdate(String version) {
        this.version = version;
        System.out.println("Installing " + version);
    }

    @Override
    public String getCurrentVersion() {
        return version;
    }
}
