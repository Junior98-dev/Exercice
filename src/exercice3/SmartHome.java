package exercice3;


import java.util.ArrayList;
import java.util.List;

// ----------------- SmartHome Manager -----------------
public class SmartHome {
    private List<Connectable> devices = new ArrayList<>();

    public void addDevice(Connectable device) {
        devices.add(device);
    }

    public void connedAll(){
        for (Connectable device : devices) {
            device.connect();
        }
    }

    public void disconnedAll(){
        for (Connectable device : devices) {
            device.disconnect();
        }
    }

    public void checkAllUpdates(){
        for (Connectable device : devices) {
            if(device instanceof Updatable){
                ((Updatable) device).checkForUpdates();
            }
        }
    }

    }
}
