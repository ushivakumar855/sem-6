package Problem2_Proxy;

import java.util.HashMap;
import java.util.Map;

public class VideoProxy implements Video {
    private String name;
    private static Map<String, RealVideo> videoCache = new HashMap<>();

    public VideoProxy(String name) {
        this.name = name;
    }

    @Override
    public void loadVideo(String name) {
        // Implementation handled by lazy loading in playVideo or explicitly if needed
    }

    @Override
    public void playVideo() {
        if (!videoCache.containsKey(name)) {
            videoCache.put(name, new RealVideo(name));
        } else {
            System.out.println("Retrieving " + name + " from cache...");
        }
        videoCache.get(name).playVideo();
    }
}
