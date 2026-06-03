package Problem2_Proxy;

public class Main {
    public static void main(String[] args) {
        Video video1 = new VideoProxy("Interstellar.mp4");
        Video video2 = new VideoProxy("Inception.mp4");

        System.out.println("First request for Interstellar:");
        video1.playVideo();

        System.out.println("\nSecond request for Interstellar (Cached):");
        video1.playVideo();

        System.out.println("\nFirst request for Inception:");
        video2.playVideo();
    }
}
