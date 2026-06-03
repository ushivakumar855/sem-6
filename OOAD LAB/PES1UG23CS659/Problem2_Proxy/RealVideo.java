package Problem2_Proxy;

public class RealVideo implements Video {
    private String name;

    public RealVideo(String name) {
        this.name = name;
        loadVideo(name);
    }

    @Override
    public void loadVideo(String name) {
        System.out.println("Loading high-resolution video: " + name + " (Resource intensive operation...)");
    }

    @Override
    public void playVideo() {
        System.out.println("Playing video: " + name);
    }
}
