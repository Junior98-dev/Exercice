package exercice1;

public class VolumeController {
    private int volume; // 0–100
    private boolean muted;

    public VolumeController() {
        this.volume = 50;
        this.muted = false;
    }

    public void setVolume(int volume) {
        if (volume < 0) volume = 0;
        if (volume > 100) volume = 100;
        this.volume = volume;
        System.out.println("Volume set to " + this.volume);
    }

    public void mute() {
        muted = true;
        System.out.println("Muted");
    }

    public void unmute() {
        muted = false;
        System.out.println("Unmuted");
    }
}
