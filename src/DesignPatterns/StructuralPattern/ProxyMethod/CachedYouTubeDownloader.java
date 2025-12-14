package DesignPatterns.StructuralPattern.ProxyMethod;

import java.util.HashMap;
import java.util.Map;

public class CachedYouTubeDownloader implements YouTubeDownloader {

    private RealYouTubeDownloader realDownloader = new RealYouTubeDownloader();
    private Map<String, String> cache = new HashMap<>();

    @Override
    public String downloadVideo(String url) {

        if (cache.containsKey(url)) {
            System.out.println("Cache hit! Returning cached video...");
            return cache.get(url);
        }

        System.out.println("Cache miss! Downloading from YouTube...");
        String video = realDownloader.downloadVideo(url);

        cache.put(url, video);
        return video;
    }
}
