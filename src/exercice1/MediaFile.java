package exercice1;

public class MediaFile implements Playable, Downloadable {


    private String fileName;
    private long size;
    private int duration;

    public MediaFile(String fileName, long size, int duration) {
        this.fileName = fileName;
        this.size = size;
        this.duration = duration;
    }

    //Getters
    public String getFileName() {return fileName;}
    public long getSize() {return size;}
    public int getDuration() {return duration;}

    @Override
    public void download() {
        System.out.println("Downloading " + fileName);
    }

    @Override
    public void play() {
        System.out.println("Playing " + fileName);
    }

    @Override
    public void pause() {
        System.out.println("Pausing " + fileName);
    }

    @Override
    public void stop() {
        System.out.println("Stopping " + fileName);
    }
}
